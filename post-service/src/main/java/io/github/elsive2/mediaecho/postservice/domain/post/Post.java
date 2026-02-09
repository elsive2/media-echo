package io.github.elsive2.mediaecho.postservice.domain.post;

import io.github.elsive2.mediaecho.sharedcontext.dto.DomainEvent;
import lombok.Builder;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Builder
public record Post(
        PostId id,
        String title,
        String description,
        Set<TagId> tags,
        Set<MediaId> images,
        UserId userId,
        Status status
) {
    public static final List<DomainEvent> events = new ArrayList<>();

    public static final int MAX_MEDIA_SIZE = 100;

    public static void initPost(final int mediaSize) {
        if (mediaSize < MAX_MEDIA_SIZE) {
            throw new MaxMediaSizeExceededException(mediaSize, MAX_MEDIA_SIZE);
        }

        events.add(new PostInitializedEvent());
    }

    public static List<DomainEvent> pullEvents() {
        List<DomainEvent> domainEvents = List.copyOf(events);
        events.clear();
        return domainEvents;
    }
}
