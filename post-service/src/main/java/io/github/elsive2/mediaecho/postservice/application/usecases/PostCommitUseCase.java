package io.github.elsive2.mediaecho.postservice.application.usecases;

import io.github.elsive2.mediaecho.postservice.application.command.PostCommitCommand;
import io.github.elsive2.mediaecho.postservice.application.ports.PostRepository;
import io.github.elsive2.mediaecho.postservice.application.ports.PrepareUploadService;
import io.github.elsive2.mediaecho.postservice.application.result.CompleteUploadResult;
import io.github.elsive2.mediaecho.postservice.application.result.PostCreatedResult;
import io.github.elsive2.mediaecho.postservice.domain.post.Media;
import io.github.elsive2.mediaecho.postservice.domain.post.Post;
import io.github.elsive2.mediaecho.sharedcontext.application.ports.EventBus;
import io.github.elsive2.mediaecho.sharedcontext.application.usecases.UseCase;
import io.github.elsive2.mediaecho.sharedcontext.domain.aggregate.PostId;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public final class PostCommitUseCase implements UseCase<PostCreatedResult, PostCommitCommand> {
    private final PrepareUploadService prepareUploadService;
    private final PostRepository postRepository;
    private final EventBus eventBus;

    @Override
    @NotNull
    public PostCreatedResult handle(@NotNull final PostCommitCommand command) {
        Set<CompleteUploadResult> uploadResults = prepareUploadService.completeUpload(command.id(), command.userId(), command.media());

        try {
            Set<Media> media = uploadResults.stream().map(res ->
                    Media.of(res.mediaId(), new PostId(command.id()), res.extension())
            ).collect(Collectors.toSet());

            Post post = Post.create(
                    command.id(),
                    command.title(),
                    command.description(),
                    command.tags(),
                    media,
                    command.userId()
            );

            postRepository.save(post);

            post.pullEvents().forEach(eventBus::publish);

            Set<String> urls = uploadResults.stream().map(CompleteUploadResult::url).collect(Collectors.toSet());
            return PostCreatedResult.ofAggregate(post, urls);
        } catch (Exception e) {
            prepareUploadService.compensateUpload(command.id(), command.userId());
            throw e;
        }
    }
}
