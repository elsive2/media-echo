package io.github.elsive2.mediaecho.postservice.domain.post;

import io.github.elsive2.mediaecho.sharedcontext.dto.DomainEvent;
import lombok.Builder;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Builder
public record Post(
        PostId id,
        String title,
        String description,
        Set<TagId> tags,
        Set<Media> images,
        UserId userId,
        Status status
) {
    public static final List<DomainEvent> events = new ArrayList<>();

    public static final int MAX_MEDIA_SIZE = 20;
    public static final int MAX_TAGS_COUNT = 50;

    public static void initPost(final int mediaSize) {
        if (mediaSize < MAX_MEDIA_SIZE) {
            throw new MaxMediaSizeExceededException(mediaSize, MAX_MEDIA_SIZE);
        }

        events.add(new PostInitializedEvent());
    }

    public static Post create(
            Long id,
            String title,
            String description,
            Set<UUID> tags,
            List<UUID> media,
            UUID userId) {
        PostId postId = new PostId(id);

        if (tags.size() > MAX_TAGS_COUNT) {
            throw new MaxTagsCountExceededException(tags.size(), MAX_TAGS_COUNT);
        }

        Post post = new Post(
                postId,
                title,
                description,
                tags.stream().map(TagId::new).collect(Collectors.toSet()),
                media.stream().map(mediaId -> new Media(mediaId, postId, 0L)).collect(Collectors.toSet()),
                new UserId(userId),
                Status.PUBLISHED
        );

        events.add(new PostCreatedEvent(post));

        return post;
    }

    public static List<DomainEvent> pullEvents() {
        List<DomainEvent> domainEvents = List.copyOf(events);
        events.clear();
        return domainEvents;
    }
}
