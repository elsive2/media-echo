package io.github.elsive2.mediaecho.postservice.infrastructure.service;

import io.github.elsive2.mediaecho.postservice.application.command.PostCommitCommand;
import io.github.elsive2.mediaecho.postservice.application.ports.PrepareUploadService;
import io.github.elsive2.mediaecho.postservice.application.result.CompleteUploadResult;
import io.github.elsive2.mediaecho.postservice.application.result.PreSignMultipartUploadResult;
import io.github.elsive2.mediaecho.postservice.domain.post.Media;
import io.github.elsive2.mediaecho.postservice.domain.post.PostId;
import io.github.elsive2.mediaecho.postservice.infrastructure.dto.result.MinioMediaResult;
import io.github.elsive2.mediaecho.postservice.infrastructure.enums.UploadSessionState;
import io.github.elsive2.mediaecho.postservice.infrastructure.exception.IllegalUploadSessionStateException;
import io.github.elsive2.mediaecho.postservice.infrastructure.exception.UploadSessionNotFoundException;
import io.github.elsive2.mediaecho.postservice.infrastructure.persistence.redis.entity.UploadSession;
import io.github.elsive2.mediaecho.postservice.infrastructure.persistence.redis.repository.UploadSessionRepository;
import io.minio.messages.Part;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public final class MinioPrepareUploadService implements PrepareUploadService {
    private final MinioService minioService;
    private final UploadSessionRepository uploadSessionRepository;

    @Override
    public @NotNull List<MinioMediaResult> prepareUpload(
            @NotNull List<Media> media,
            @NotNull Long postId,
            @NotNull UUID userId
    ) {
        UploadSession.UploadSessionId uploadSessionId = new UploadSession.UploadSessionId(
                postId, userId
        );

        UploadSession uploadSession;
        Optional<UploadSession> uploadSessionOpt = uploadSessionRepository.findById(uploadSessionId.generateKey());
        if (uploadSessionOpt.isPresent()
                && UploadSessionState.getInitRetryableStates().contains(uploadSessionOpt.get().getState())) {
            uploadSession = uploadSessionOpt.get();
        } else {
            uploadSession = UploadSession.of(uploadSessionId);
        }
        uploadSessionRepository.save(uploadSession);

        try {
            List<CompletableFuture<PreSignMultipartUploadResult>> preSignUploadFutures = new ArrayList<>();
            for (Media mediaEl : media) {
                preSignUploadFutures.add(minioService.preSignMultipartUpload(
                        mediaEl.generateMediaPath(), mediaEl.size()
                ));
            }

            List<UploadSession.UploadSessionMedia> uploadMediaEntity = new ArrayList<>();
            List<MinioMediaResult> minioMediaResults = preSignUploadFutures.stream()
                    .map(CompletableFuture::join)
                    .map(res -> {
                        Media mediaEl = Media.fromKey(res.mediaId());
                        uploadMediaEntity.add(
                                new UploadSession.UploadSessionMedia(mediaEl.id(), res.uploadId(), mediaEl.extension())
                        );

                        return new MinioMediaResult(
                                mediaEl.id(),
                                res.parts().stream().map(partDto ->
                                        new MinioMediaResult.PartResult(
                                                partDto.uploadUrl(),
                                                partDto.part()
                                        )
                                ).toList()
                        );
                    }).toList();

            uploadSession.setMedia(uploadMediaEntity);
            uploadSession.setState(UploadSessionState.PRESIGNED);

            return minioMediaResults;
        } catch (Exception e) {
            uploadSession.setState(UploadSessionState.INIT_ABORTED);
            throw e;
        } finally {
            uploadSessionRepository.save(uploadSession);
        }
    }

    @SneakyThrows
    @Override
    public @NonNull Set<CompleteUploadResult> completeUpload(
            @NonNull Long postId,
            @NotNull UUID userId,
            @NonNull List<PostCommitCommand.MediaDto> media
    ) {
        var uploadSessionId = new UploadSession.UploadSessionId(postId, userId);
        UploadSession uploadSession = uploadSessionRepository.findById(uploadSessionId.generateKey())
                .orElseThrow(() -> new UploadSessionNotFoundException(uploadSessionId));

        if (!UploadSessionState.getCommitRetryableStates().contains(uploadSession.getState())) {
            throw new IllegalUploadSessionStateException();
        }

        uploadSession.setState(UploadSessionState.UPLOADING);
        try {
            Map<UUID, UploadSession.UploadSessionMedia> groupedUploadSessionMedia = uploadSession.getMedia().stream().collect(Collectors.toMap(
                    UploadSession.UploadSessionMedia::id,
                    Function.identity(),
                    (v1, v2) -> v1
            ));

            Set<CompleteUploadResult> results = new HashSet<>();
            for (PostCommitCommand.MediaDto mediaEl : media) {
                UploadSession.UploadSessionMedia uploadSessionMedia = groupedUploadSessionMedia.get(mediaEl.mediaId());

                if (uploadSessionMedia == null || !StringUtils.hasText(uploadSessionMedia.uploadId())) {
                    continue;
                }

                Part[] parts = mediaEl.parts()
                        .stream()
                        .map(partDto -> new Part(partDto.partNum(), partDto.partId()))
                        .toArray(Part[]::new);

                String objectKey = Media.generateMediaPath(new PostId(postId), mediaEl.mediaId(), uploadSessionMedia.extension());
                minioService.completeMultipartUpload(
                        objectKey,
                        parts,
                        uploadSessionMedia.uploadId()
                ).thenAccept(res -> {
                    results.add(
                            new CompleteUploadResult(
                                    mediaEl.mediaId(),
                                    objectKey,
                                    uploadSessionMedia.extension()
                            )
                    );
                    uploadSession.setState(UploadSessionState.FINALIZED);
                }).get();
            }
            return results;
        } catch (Exception e) {
            uploadSession.setState(UploadSessionState.COMMIT_ABORTED);
            throw e;
        } finally {
            uploadSessionRepository.save(uploadSession);
        }
    }

    @Override
    public void compensateUpload(
            @NonNull Long postId,
            @NonNull UUID userId
    ) {
        var uploadSessionId = new UploadSession.UploadSessionId(postId, userId);

        Optional<UploadSession> uploadSessionOpt = uploadSessionRepository
                .findById(uploadSessionId.generateKey());

        if (uploadSessionOpt.isEmpty()) {
            return;
        }

        UploadSession uploadSession = uploadSessionOpt.get();

        if (uploadSession.getState() != UploadSessionState.FINALIZED) {
            return;
        }

        try {
            for (UploadSession.UploadSessionMedia media : uploadSession.getMedia()) {
                String objectKey = Media.generateMediaPath(new PostId(postId), media.id(), media.extension());

                minioService.removeObject(objectKey);
            }

            uploadSession.setState(UploadSessionState.COMPENSATED);
        } catch (Exception e) {
            // At this point we DO NOT rethrow
            // Saga recovery or background retry will handle it
            log.error(
                    "Upload compensation failed for postId={}, userId={}",
                    postId,
                    userId,
                    e
            );
        } finally {
            uploadSessionRepository.save(uploadSession);
        }
    }

}
