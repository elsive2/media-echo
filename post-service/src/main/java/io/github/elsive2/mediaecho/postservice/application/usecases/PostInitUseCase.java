package io.github.elsive2.mediaecho.postservice.application.usecases;

import io.github.elsive2.mediaecho.postservice.application.command.PostInitCommand;
import io.github.elsive2.mediaecho.postservice.application.ports.PrepareUploadService;
import io.github.elsive2.mediaecho.postservice.application.result.MediaResult;
import io.github.elsive2.mediaecho.postservice.application.result.PostInitResult;
import io.github.elsive2.mediaecho.postservice.domain.post.Media;
import io.github.elsive2.mediaecho.postservice.domain.post.Post;
import io.github.elsive2.mediaecho.sharedcontext.application.ports.IdGenerator;
import io.github.elsive2.mediaecho.sharedcontext.application.usecases.UseCase;
import io.github.elsive2.mediaecho.sharedcontext.domain.aggregate.PostId;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
public final class PostInitUseCase implements UseCase<PostInitResult, PostInitCommand> {
    private final IdGenerator idGenerator;
    private final PrepareUploadService prepareUploadService;

    @NotNull
    @Override
    public PostInitResult handle(@NotNull final PostInitCommand command) {
        // TODO: Cache strategies
        long postId = idGenerator.generateId();

        List<String> extensions = command.media()
                .stream()
                .map(PostInitCommand.MediaDto::extension)
                .toList();
        Post.validateInitPost(command.media().size(), extensions);

        List<Media> media = command.media().stream().map(mediaDto ->
                new Media(UUID.randomUUID(), new PostId(postId), mediaDto.size(), mediaDto.extension())
        ).toList();

        List<? extends MediaResult> mediaResult = prepareUploadService.prepareUpload(media, postId, command.userId());

        return PostInitResult.builder()
                .id(postId)
                .media(mediaResult)
                .build();
    }
}
