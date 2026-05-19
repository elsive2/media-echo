package io.github.elsive2.mediaecho.socialgraphservice.domain;

import io.github.elsive2.mediaecho.sharedcontext.domain.aggregate.AggregateRoot;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Getter
@EqualsAndHashCode(callSuper = false)
@ToString
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public final class Subscription extends AggregateRoot {
    private SubscriptionId subscriptionId;
    @EqualsAndHashCode.Exclude
    private Instant createdAt;

    public static Subscription create(UUID followeeId, UUID followerId) {
        if (followeeId == null || followerId == null) {
            throw new IllegalArgumentException("FolloweeId and followerId must not be null");
        }

        if (followeeId.equals(followerId)) {
            throw new IllegalArgumentException("FolloweeId and followerId must not be the same");
        }

        return new Subscription(
                new SubscriptionId(followeeId, followerId),
                Instant.now()
        );
    }
}
