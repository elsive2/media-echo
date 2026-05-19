package io.github.elsive2.mediaecho.socialgraphservice.infrastructure.dto.result;

import java.util.UUID;

public record SubscriptionSuccessResult(
        String message,
        UUID followeeId
) {
    public static SubscriptionSuccessResult active(UUID followeeId) {
        return new SubscriptionSuccessResult("Subscription is active", followeeId);
    }
}
