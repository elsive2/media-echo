package io.github.elsive2.mediaecho.postservice.domain.post;

import io.github.elsive2.mediaecho.sharedcontext.domain.aggregate.AggregateRoot;
import io.github.elsive2.mediaecho.sharedcontext.domain.aggregate.PostId;
import io.github.elsive2.mediaecho.sharedcontext.domain.aggregate.UserId;
import lombok.*;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@ToString
@EqualsAndHashCode(callSuper = false)
@Builder(access = AccessLevel.PRIVATE)
@RequiredArgsConstructor
@Getter
public final class Post extends AggregateRoot {
    private final PostId id;
    private final String title;
    private final String description;
    private final Collection<TagId> tags;
    private final Collection<Media> images;
    private final UserId userId;
    private final PostStatus status;
    // TODO: createdAt, updatedAt

    public static final int MAX_MEDIA_SIZE = 20;
    public static final int MAX_TAGS_COUNT = 50;

    private static final List<String> ACCEPTABLE_EXTENSIONS = List.of(
            "jpeg", "jpg", "png"
    );

    public static void validateInitPost(
            final int mediaSize,
            @NotNull final List<String> extensions
    ) {
        if (mediaSize > MAX_MEDIA_SIZE) {
            throw new MaxMediaSizeExceededException(mediaSize, MAX_MEDIA_SIZE);
        }

        for (String extension : extensions) {
            if (!ACCEPTABLE_EXTENSIONS.contains(extension)) {
                throw new WrongUploadExtensionException(extension, ACCEPTABLE_EXTENSIONS);
            }
        }
    }

    public static Post create(
            @NotNull Long id,
            @NotNull String title,
            @NotNull String description,
            @NotNull Collection<UUID> tags,
            @NotNull Collection<Media> media,
            @NotNull UUID userId
    ) {
        PostId postId = new PostId(id);

        if (tags.size() > MAX_TAGS_COUNT) {
            throw new MaxTagsCountExceededException(tags.size(), MAX_TAGS_COUNT);
        }

        Post post = Post.builder()
                .id(postId)
                .title(title)
                .description(description)
                .tags(tags.stream().map(TagId::new).collect(Collectors.toSet()))
                .images(media)
                .userId(new UserId(userId))
                .status(PostStatus.PUBLISHED)
                .build();

        post.addEvent(new PostCreatedEvent(post));

        return post;
    }
}
