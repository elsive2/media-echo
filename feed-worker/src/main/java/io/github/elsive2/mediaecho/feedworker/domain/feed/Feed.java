package io.github.elsive2.mediaecho.feedworker.domain.feed;


import io.github.elsive2.mediaecho.sharedcontext.domain.aggregate.PostId;
import io.github.elsive2.mediaecho.sharedcontext.domain.aggregate.UserId;
import lombok.AccessLevel;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Data
@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
public final class Feed {
    private final UserId userId;
    private final UserId authorId;
    private final PostId postId;
    private final Instant createdAt;
    private final Instant updatedAi;

    public static Feed of(UUID userId, UUID authorId, Long postId) {
        return new Feed(
                new UserId(userId),
                new UserId(authorId),
                new PostId(postId),
                Instant.now(),
                Instant.now()
        );
    }
}
