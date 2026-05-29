package io.github.elsive2.mediaecho.notificationservice.application.ports;

import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.UUID;
import java.util.function.Consumer;

public interface SubscriptionRepository {
    void scanSubscriberIds(
            @NotNull UUID userId,
            @NotNull Consumer<List<UUID>> batchConsumer
    );
}
