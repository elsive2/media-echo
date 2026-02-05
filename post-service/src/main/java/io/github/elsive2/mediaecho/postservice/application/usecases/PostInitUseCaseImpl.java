package io.github.elsive2.mediaecho.postservice.application.usecases;

import io.github.elsive2.mediaecho.postservice.application.command.PostInitCommand;
import io.github.elsive2.mediaecho.postservice.application.ports.FileStorage;
import io.github.elsive2.mediaecho.postservice.application.ports.IdGenerator;
import io.github.elsive2.mediaecho.postservice.application.result.PostInitResult;
import io.github.elsive2.mediaecho.postservice.application.ports.PostUploadIdempRepository;
import io.github.elsive2.mediaecho.postservice.application.result.PreSignMultipartUploadResult;
import io.github.elsive2.mediaecho.postservice.domain.idemp.PostUploadIdemp;
import io.github.elsive2.mediaecho.postservice.domain.idemp.PostUploadIdempId;
import io.github.elsive2.mediaecho.postservice.domain.idemp.PostUploadIdempMedia;
import io.github.elsive2.mediaecho.postservice.domain.idemp.PostUploadIdempMediaId;
import io.github.elsive2.mediaecho.postservice.domain.upload.UploadSessionMedia;
import io.github.elsive2.mediaecho.postservice.domain.upload.UploadSessionMediaId;
import io.github.elsive2.mediaecho.postservice.domain.upload.UploadSessionUploadId;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RequiredArgsConstructor
public class PostInitUseCaseImpl implements PostInitUseCase {
    private final PostUploadIdempRepository postUploadIdempRepository;
    private final IdGenerator idGenerator;
    private final FileStorage storage;

    @NotNull
    @Override
    public PostInitResult handle(@NotNull final PostInitCommand command) {
        PostUploadIdempId postUploadIdempId = new PostUploadIdempId(command.userId(), command.clientRequestId());

        Optional<PostUploadIdemp> postUploadIdempOpt = postUploadIdempRepository.findById(postUploadIdempId);
        // If idemp key is found - get cached response
        if (postUploadIdempOpt.isPresent()) {
            return PostInitResult.builder()
                    .build();
        }

        long postId = idGenerator.generateId();
        List<CompletableFuture<PreSignMultipartUploadResult>> preSignUploadFutures = new ArrayList<>();
        List<UploadSessionMedia> uploadSessionMedia = new ArrayList<>();
        List<PostUploadIdempMedia> postUploadIdempMedia = new ArrayList<>();
        for (PostInitCommand.MediaDto mediaEl : command.media()) {
            UUID mediaId = UUID.randomUUID();

            preSignUploadFutures.add(storage.preSignMultipartUpload(
                    generateMediaPath(postId, mediaId), mediaEl.size()
            ));

            // save for idemp res
            postUploadIdempMedia.add(
                    new PostUploadIdempMedia(
                            new PostUploadIdempMediaId(mediaId), mediaEl.size()
                    )
            );
        }

        List<PostInitResult.MediaResult> mediaRes = preSignUploadFutures.stream()
                .map(CompletableFuture::join)
                .map(res -> {
                    uploadSessionMedia.add(
                            new UploadSessionMedia(
                                    new UploadSessionMediaId(res.mediaId()),
                                    new UploadSessionUploadId(res.uploadUrl())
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

        // todo: can i invoke a repo of another domain to save upload session?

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
