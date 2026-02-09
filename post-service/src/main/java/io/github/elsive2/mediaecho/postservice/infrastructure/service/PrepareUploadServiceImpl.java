package io.github.elsive2.mediaecho.postservice.infrastructure.service;

import io.github.elsive2.mediaecho.postservice.application.ports.PrepareUploadService;
import io.github.elsive2.mediaecho.postservice.application.result.PreSignMultipartUploadResult;
import io.github.elsive2.mediaecho.postservice.domain.post.MediaId;
import io.github.elsive2.mediaecho.postservice.infrastructure.dto.result.MinioMediaResult;
import io.github.elsive2.mediaecho.postservice.infrastructure.persistence.redis.entity.UploadSession;
import io.github.elsive2.mediaecho.postservice.infrastructure.persistence.redis.repository.UploadSessionRepository;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
public final class PrepareUploadServiceImpl implements PrepareUploadService {
    private final MinioService minioService;
    private final UploadSessionRepository uploadSessionRepository;

    @Override
    public @NotNull List<MinioMediaResult> prepareUpload(
            @NotNull List<MediaId> mediaIds,
            @NotNull Long postId,
            @NotNull UUID userId
    ) {
        List<CompletableFuture<PreSignMultipartUploadResult>> preSignUploadFutures = new ArrayList<>();
        for (MediaId mediaId : mediaIds) {
            preSignUploadFutures.add(minioService.preSignMultipartUpload(
                    mediaId.generateMediaPath(), mediaId.size()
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
}
