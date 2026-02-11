package io.github.elsive2.mediaecho.postservice.domain.post;

import io.github.elsive2.mediaecho.sharedcontext.domain.aggregate.AggregateRoot;
import lombok.*;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@ToString
@EqualsAndHashCode(callSuper = false)
@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
@Builder(access = AccessLevel.PRIVATE)
@Getter
public final class Post extends AggregateRoot {
    private final PostId id;
    private final String title;
    private final String description;
    private final Set<TagId> tags;
    private final Set<Media> images;
    private final UserId userId;
    private final Status status;

    public static final int MAX_MEDIA_SIZE = 20;
    public static final int MAX_TAGS_COUNT = 50;

    public static void validateInitPost(final int mediaSize) {
        if (mediaSize > MAX_MEDIA_SIZE) {
            throw new MaxMediaSizeExceededException(mediaSize, MAX_MEDIA_SIZE);
        }
    }

    public static Post create(
            @NotNull Long id,
            @NotNull String title,
            @NotNull String description,
            @NotNull Set<UUID> tags,
            @NotNull List<UUID> media,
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
                .images(media.stream().map(mediaId -> Media.of(mediaId, postId)).collect(Collectors.toSet()))
                .userId(new UserId(userId))
                .status(Status.PUBLISHED)
                .build();

        post.addEvent(new PostCreatedEvent(post));

        return post;
    }
}
