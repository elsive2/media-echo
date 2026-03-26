package io.github.elsive2.mediaecho.socialgraphservice.domain;

import java.util.UUID;

public record SubscriptionId(
        UUID followeeId,
        UUID followerId
) {
}
