package io.github.elsive2.mediaecho.feedservice.domain.feed;

import io.github.elsive2.mediaecho.sharedcontext.domain.aggregate.PostId;
import io.github.elsive2.mediaecho.sharedcontext.domain.aggregate.UserId;
import lombok.AccessLevel;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Data
@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
public final class FeedCelebrity {
    private final UserId celebrityId;
    private final PostId postId;
    private final Instant createdAt;
    private final Instant updatedAi;

    public static FeedCelebrity of(UUID celebrityId, Long postId) {
        Instant now = Instant.now();
        return restore(celebrityId, postId, now, now);
    }

    public static FeedCelebrity restore(
            UUID celebrityId,
            Long postId,
            Instant createdAt,
            Instant updatedAt
    ) {
        return new FeedCelebrity(
                new UserId(celebrityId),
                new PostId(postId),
                createdAt,
                updatedAt
        );
    }
}
