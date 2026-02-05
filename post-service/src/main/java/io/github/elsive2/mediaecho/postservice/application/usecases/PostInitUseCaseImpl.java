package io.github.elsive2.mediaecho.postservice.application.usecases;

import io.github.elsive2.mediaecho.postservice.application.command.PostInitCommand;
import io.github.elsive2.mediaecho.postservice.application.ports.FileStorage;
import io.github.elsive2.mediaecho.postservice.application.ports.IdGenerator;
import io.github.elsive2.mediaecho.postservice.application.ports.UploadSessionRepository;
import io.github.elsive2.mediaecho.postservice.application.result.PostInitResult;
import io.github.elsive2.mediaecho.postservice.application.result.PreSignMultipartUploadResult;
import io.github.elsive2.mediaecho.postservice.domain.upload.*;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

import java.util.*;
import java.util.concurrent.CompletableFuture;

@RequiredArgsConstructor
public final class PostInitUseCaseImpl implements PostInitUseCase {
    private final UploadSessionRepository uploadSessionRepository;
    private final IdGenerator idGenerator;
    private final FileStorage storage;

    @NotNull
    @Override
    public PostInitResult handle(@NotNull final PostInitCommand command) {
        List<CompletableFuture<PreSignMultipartUploadResult>> preSignUploadFutures = new ArrayList<>();
        UploadSessionId uploadSessionId = new UploadSessionId(command.userId(), command.clientRequestId());

        Optional<UploadSession> postUploadIdempOpt = uploadSessionRepository.findById(uploadSessionId);
        // If idemp key is found - get cached response
        if (postUploadIdempOpt.isPresent()) {
            UploadSession uploadSession = postUploadIdempOpt.get();
            long postId = uploadSession.postId().id();
            for (UploadSessionMedia mediaEl : uploadSession.media()) {
                preSignUploadFutures.add(storage.preSignMultipartUpload(
                        generateMediaPath(postId, mediaEl.mediaId().id()
                        ), mediaEl.size()
                ));
            }

            List<PostInitResult.MediaResult> mediaRes = preSignUploadFutures.stream()
                    .map(CompletableFuture::join)
                    .map(res ->
                        new PostInitResult.MediaResult(
                                res.mediaId(),
                                res.parts().stream().map(partDto ->
                                        new PostInitResult.PartResult(
                                                partDto.uploadUrl(),
                                                partDto.part()
                                        )
                                ).toList()
                        )
                    ).toList();

            return PostInitResult.builder()
                    .id(postId)
                    .media(mediaRes)
                    .build();
        }

        long postId = idGenerator.generateId();
        List<UploadSessionMedia> uploadSessionMedia = new ArrayList<>();
        Map<UUID, Long> sizeMap = new HashMap<>();
        for (PostInitCommand.MediaDto mediaEl : command.media()) {
            UUID mediaId = UUID.randomUUID();

            preSignUploadFutures.add(storage.preSignMultipartUpload(
                    generateMediaPath(postId, mediaId), mediaEl.size()
            ));

            // Save for future mapping
            sizeMap.put(mediaId, mediaEl.size());
        }

        List<PostInitResult.MediaResult> mediaRes = preSignUploadFutures.stream()
                .map(CompletableFuture::join)
                .map(res -> {
                    uploadSessionMedia.add(
                            new UploadSessionMedia(
                                    new UploadSessionMediaId(res.mediaId()),
                                    new UploadSessionUploadId(res.uploadId()),
                                    sizeMap.get(res.mediaId())
                            )
                    );

                    return new PostInitResult.MediaResult(
                            res.mediaId(),
                            res.parts().stream().map(partDto ->
                                    new PostInitResult.PartResult(
                                            partDto.uploadUrl(),
                                            partDto.part()
                                    )
                            ).toList()
                    );
                }).toList();

        UploadSession uploadSession = UploadSession.builder()
                .id(new UploadSessionId(command.clientRequestId(), command.userId()))
                .postId(new UploadSessionPostId(postId))
                .media(uploadSessionMedia)
                .build();

        uploadSessionRepository.save(uploadSession);

        return PostInitResult.builder()
                .id(postId)
                .media(mediaRes)
                .build();
    }

    @NonNull
    private String generateMediaPath(long postId, @NotNull UUID mediaId) {
        return "%s/%s".formatted(String.valueOf(postId), mediaId.toString());
    }
}
