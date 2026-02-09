package io.github.elsive2.mediaecho.postservice.infrastructure.service;

import io.github.elsive2.mediaecho.postservice.application.command.PostCommitCommand;
import io.github.elsive2.mediaecho.postservice.application.ports.PrepareUploadService;
import io.github.elsive2.mediaecho.postservice.application.result.PreSignMultipartUploadResult;
import io.github.elsive2.mediaecho.postservice.domain.post.Media;
import io.github.elsive2.mediaecho.postservice.domain.post.PostId;
import io.github.elsive2.mediaecho.postservice.infrastructure.dto.result.MinioMediaResult;
import io.github.elsive2.mediaecho.postservice.infrastructure.exception.UploadSessionNotFoundException;
import io.github.elsive2.mediaecho.postservice.infrastructure.persistence.redis.entity.UploadSession;
import io.github.elsive2.mediaecho.postservice.infrastructure.persistence.redis.repository.UploadSessionRepository;
import io.minio.messages.Part;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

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
                    uploadMediaEntity.add(
                            new UploadSession.UploadSessionMedia(res.mediaId(), res.uploadId())
                    );

                    return new MinioMediaResult(
                            res.mediaId(),
                            res.parts().stream().map(partDto ->
                                    new MinioMediaResult.PartResult(
                                            partDto.uploadUrl(),
                                            partDto.part()
                                    )
                            ).toList()
                    );
                }).toList();

        UploadSession uploadSession = new UploadSession(
                new UploadSession.UploadSessionId(
                        postId, userId
                ),
                uploadMediaEntity
        );

        uploadSessionRepository.save(uploadSession);

        return minioMediaResults;
    }

    @Override
    public Set<String> completeUpload(
            @NonNull Long postId,
            @NotNull UUID userId,
            @NonNull List<PostCommitCommand.MediaDto> media
    ) {
        // todo: transaction saga
        var uploadSessionId = new UploadSession.UploadSessionId(postId, userId);
        UploadSession uploadSession = uploadSessionRepository.findById(uploadSessionId)
                .orElseThrow(() -> new UploadSessionNotFoundException(uploadSessionId));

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
            );
            imageUrls.add(objectKey);
        }
        return imageUrls;
    }
}
