package io.github.elsive2.mediaecho.postservice.application.usecases;

import io.github.elsive2.mediaecho.postservice.application.command.PostCommitCommand;
import io.github.elsive2.mediaecho.postservice.application.ports.FileStorage;
import io.github.elsive2.mediaecho.postservice.application.ports.PostRepository;
import io.github.elsive2.mediaecho.postservice.application.ports.UploadSessionRepository;
import io.github.elsive2.mediaecho.postservice.application.result.PostCreatedResult;
import io.github.elsive2.mediaecho.postservice.domain.post.MediaId;
import io.github.elsive2.mediaecho.postservice.domain.post.Post;
import io.github.elsive2.mediaecho.postservice.domain.post.PostId;
import io.github.elsive2.mediaecho.postservice.domain.post.UserId;
import io.github.elsive2.mediaecho.postservice.domain.upload.*;
import io.github.elsive2.mediaecho.sharedcontext.exception.ClientException;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public final class PostCommitUseCaseImpl implements PostCommitUseCase {
    private final UploadSessionRepository uploadSessionRepository;
    private final PostRepository postRepository;
    private final FileStorage fileStorage;

    @Override
    @NotNull
    public PostCreatedResult commit(@NotNull final PostCommitCommand command) {
        // todo: transaction saga
        PostId postId = new PostId(command.id());
        UploadSessionId uploadSessionId = new UploadSessionId(new UploadSessionPostId(command.id()), new UploadSessionUserId(command.userId()));
        UploadSession uploadSession = uploadSessionRepository.findById(uploadSessionId)
                .orElseThrow(() -> new ClientException("UPLOAD_SESSION_NOT_FOUND", "Upload session not found")); // TODO: Domain exceptions

        Map<UploadSessionMediaId, List<UploadSessionUploadId>> groupedUploadSession = uploadSession.media().stream().collect(
                Collectors.groupingBy(
                        UploadSessionMedia::mediaId,
                        Collectors.mapping(UploadSessionMedia::uploadId, Collectors.toList())
                )
        );

        for (PostCommitCommand.MediaDto mediaEl : command.media()) {
            List<UploadSessionUploadId> uploadUrls = groupedUploadSession.get(new UploadSessionMediaId(mediaEl.mediaId()));

            if (CollectionUtils.isEmpty(uploadUrls)) {
                continue;
            }

            fileStorage.completeMultipartUpload(
                    (new MediaId(mediaEl.mediaId(), postId)).generateMediaPath(),
                    mediaEl.parts(),
                    uploadUrls.getFirst().id()
            );
        }

        List<UUID> images = command.media()
                .stream()
                .map(PostCommitCommand.MediaDto::mediaId)
                .toList();

        Post post = Post.builder()
                .id(postId)
                .title(command.title())
                .description(command.description())
                .images(images.stream().map(uuid -> new MediaId(uuid, postId)).collect(Collectors.toSet()))
                .userId(new UserId(1L)) // TODO: User
                .build();

        postRepository.save(post);

        return PostCreatedResult.builder()
                .id(post.id().id())
                .title(post.title())
                .description(post.description())
                .imageUrls(
                        post.images().stream().map(mediaId ->
                                fileStorage.generateImageUrl(mediaId.generateMediaPath())
                        ).collect(Collectors.toSet()))
                .tags(post.tags().stream().map(tagId -> tagId.id().toString()).collect(Collectors.toSet())) // TODO: tags
                .build();
    }
}
