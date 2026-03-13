package io.github.elsive2.mediaecho.feedworker.domain.feed;


import lombok.AccessLevel;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Data
@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
public final class Feed {
    private final UUID userId;
    private final UUID authorId;
    private final Long postId;
    private final Instant createdAt;
    private final Instant updatedAi;

    public static Feed of(UUID userId, UUID authorId, Long postId) {
        return new Feed(userId, authorId, postId, Instant.now(), Instant.now());
    }
}
