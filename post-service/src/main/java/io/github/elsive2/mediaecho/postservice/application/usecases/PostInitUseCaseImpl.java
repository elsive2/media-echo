package io.github.elsive2.mediaecho.postservice.application.usecases;

import io.github.elsive2.mediaecho.postservice.application.command.PostInitCommand;
import io.github.elsive2.mediaecho.postservice.application.ports.IdGenerator;
import io.github.elsive2.mediaecho.postservice.application.ports.PrepareUploadService;
import io.github.elsive2.mediaecho.postservice.application.result.MediaResult;
import io.github.elsive2.mediaecho.postservice.application.result.PostInitResult;
import io.github.elsive2.mediaecho.postservice.domain.post.MediaId;
import io.github.elsive2.mediaecho.postservice.domain.post.Post;
import io.github.elsive2.mediaecho.postservice.domain.post.PostId;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
public final class PostInitUseCaseImpl implements PostInitUseCase {
    private final IdGenerator idGenerator;
    private final PrepareUploadService prepareUploadService;

    @NotNull
    @Override
    public PostInitResult handle(@NotNull final PostInitCommand command) {
        long postId = idGenerator.generateId();

        Post.initPost(command.media().size());

        List<MediaId> mediaIds = command.media().stream().map(media ->
            new MediaId(UUID.randomUUID(), new PostId(postId), media.size())
        ).toList();

        List<? extends MediaResult> mediaResult = prepareUploadService.prepareUpload(mediaIds, postId, command.userId());

        return PostInitResult.builder()
                .id(postId)
                .media(mediaResult)
                .build();
    }
}
