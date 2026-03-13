package io.github.elsive2.mediaecho.feedworker.infrastructure.service.client;

import io.github.elsive2.mediaecho.feedworker.application.service.client.SubscriptionClient;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
public class SubscriptionClientImpl implements SubscriptionClient {
    @Override
    public List<UUID> getSubscribersByAuthorId(@NotNull UUID authorId, int limit) {
        return List.of();
    }

    @Override
    public List<UUID> getSubscribersByAuthorId(@NotNull UUID authorId, int limit, UUID lastUserId) {
        return List.of();
    }
}
