package io.github.elsive2.mediaecho.postservice.application.usecases;

import io.github.elsive2.mediaecho.postservice.application.command.PostCommitCommand;
import io.github.elsive2.mediaecho.postservice.application.ports.PostRepository;
import io.github.elsive2.mediaecho.postservice.application.ports.PrepareUploadService;
import io.github.elsive2.mediaecho.postservice.application.result.PostCreatedResult;
import io.github.elsive2.mediaecho.postservice.domain.post.Post;
import io.github.elsive2.mediaecho.sharedcontext.application.ports.EventBus;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.Set;

@RequiredArgsConstructor
public final class PostCommitUseCaseImpl implements PostCommitUseCase {
    private final PrepareUploadService prepareUploadService;
    private final PostRepository postRepository;
    private final EventBus eventBus;

    @Override
    @NotNull
    public PostCreatedResult commit(@NotNull final PostCommitCommand command) {
        Set<String> urls = prepareUploadService.completeUpload(command.id(), command.userId(), command.media());

        try {
            Post post = Post.create(
                    command.id(),
                    command.title(),
                    command.description(),
                    command.tags(),
                    command.media().stream().map(PostCommitCommand.MediaDto::mediaId).toList(),
                    command.userId()
            );

            postRepository.save(post);

            PostCreatedResult result = PostCreatedResult.ofPostAggregate(post, urls);

            post.pullEvents().forEach(eventBus::publish);

            return result;
        } catch (Exception e) {
            prepareUploadService.compensateUpload(command.id(), command.userId());
            throw e;
        }
    }
}
