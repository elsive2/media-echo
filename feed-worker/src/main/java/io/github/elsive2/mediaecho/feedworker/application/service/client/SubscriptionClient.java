package io.github.elsive2.mediaecho.feedworker.application.service.client;

import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.UUID;

public interface SubscriptionClient {
    /**
     * Return subscriber ids by post author
     */
    List<UUID> getSubscribersByAuthorId(@NotNull UUID authorId, int limit);

    /**
     * Return subscriber ids by post author
     */
    List<UUID> getSubscribersByAuthorId(@NotNull UUID authorId, int limit, UUID lastUserId);
}
