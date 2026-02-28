package io.github.elsive2.mediaecho.feedworker.application.service.client;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

public interface SubscriptionClient {
    int getSubscriptionCount(@NotNull final UUID userId);
}
