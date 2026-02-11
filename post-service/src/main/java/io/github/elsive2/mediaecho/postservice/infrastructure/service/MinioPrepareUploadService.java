package io.github.elsive2.mediaecho.postservice.infrastructure.service;

import io.github.elsive2.mediaecho.postservice.application.command.PostCommitCommand;
import io.github.elsive2.mediaecho.postservice.application.ports.PrepareUploadService;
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
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.*;
import java.util.concurrent.CompletableFuture;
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
        Optional<UploadSession> uploadSessionOpt = uploadSessionRepository.findById(uploadSessionId);
        if (uploadSessionOpt.isPresent()
                && UploadSessionState.getInitRetryableStates().contains(uploadSessionOpt.get().getState())) {
            uploadSession = uploadSessionOpt.get();
        } else {
            uploadSession = new UploadSession(
                    uploadSessionId,
                    List.of(),
                    UploadSessionState.CREATED
            );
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
                        UUID mediaId = Media.fromKey(res.mediaId()).id();
                        uploadMediaEntity.add(
                                new UploadSession.UploadSessionMedia(mediaId, res.uploadId())
                        );

                        return new MinioMediaResult(
                                mediaId,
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

    @Override
    public @NonNull Set<String> completeUpload(
            @NonNull Long postId,
            @NotNull UUID userId,
            @NonNull List<PostCommitCommand.MediaDto> media
    ) {
        var uploadSessionId = new UploadSession.UploadSessionId(postId, userId);
        UploadSession uploadSession = uploadSessionRepository.findById(uploadSessionId)
                .orElseThrow(() -> new UploadSessionNotFoundException(uploadSessionId));

        if (!UploadSessionState.getCommitRetryableStates().contains(uploadSession.getState())) {
            throw new IllegalUploadSessionStateException();
        }

        uploadSession.setState(UploadSessionState.UPLOADING);
        try {
            Map<UUID, List<String>> groupedUploadSession = uploadSession.getMedia().stream().collect(
                    Collectors.groupingBy(
                            UploadSession.UploadSessionMedia::id,
                            Collectors.mapping(UploadSession.UploadSessionMedia::uploadId, Collectors.toList())
                    )
            );

            Set<String> imageUrls = new HashSet<>();
            for (PostCommitCommand.MediaDto mediaEl : media) {
                List<String> uploadIds = groupedUploadSession.get(mediaEl.mediaId());

                if (CollectionUtils.isEmpty(uploadIds)) {
                    continue;
                }

                Media postMedia = new Media(mediaEl.mediaId(), new PostId(postId), 0L);
                Part[] parts = mediaEl.parts()
                        .stream()
                        .map(partDto -> new Part(partDto.partNum(), partDto.partId()))
                        .toArray(Part[]::new);

                String objectKey = postMedia.generateMediaPath();
                minioService.completeMultipartUpload(
                        objectKey,
                        parts,
                        uploadIds.getFirst()
                ).thenAccept(res -> {
                    imageUrls.add(objectKey);
                    uploadSession.setState(UploadSessionState.FINALIZED);
                });
            }
            return imageUrls;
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
                .findById(uploadSessionId);

        if (uploadSessionOpt.isEmpty()) {
            return;
        }

        UploadSession uploadSession = uploadSessionOpt.get();

        if (uploadSession.getState() != UploadSessionState.FINALIZED) {
            return;
        }

        try {
            for (UploadSession.UploadSessionMedia media : uploadSession.getMedia()) {
                Media postMedia = new Media(
                        media.id(),
                        new PostId(postId),
                        0L
                );

                String objectKey = postMedia.generateMediaPath();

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
