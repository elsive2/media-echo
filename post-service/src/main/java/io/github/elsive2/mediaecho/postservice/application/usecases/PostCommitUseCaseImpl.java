package io.github.elsive2.mediaecho.postservice.application.usecases;

import io.github.elsive2.mediaecho.postservice.application.command.PostCommitCommand;
import io.github.elsive2.mediaecho.postservice.application.ports.PostRepository;
import io.github.elsive2.mediaecho.postservice.application.ports.PrepareUploadService;
import io.github.elsive2.mediaecho.postservice.application.result.PostCreatedResult;
import io.github.elsive2.mediaecho.postservice.domain.post.Post;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public final class PostCommitUseCaseImpl implements PostCommitUseCase {
    private final PrepareUploadService prepareUploadService;
    private final PostRepository postRepository;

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
                    command.media().stream().map(PostCommitCommand.MediaDto::mediaId).collect(Collectors.toSet()),
                    command.userId()
            );

            postRepository.save(post);

            return PostCreatedResult.ofAggregate(post, urls);
        } catch (Exception e) {
            prepareUploadService.compensateUpload(command.id(), command.userId());
            throw e;
        }
    }
}
