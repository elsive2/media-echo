package io.github.elsive2.mediaecho.feedservice.infrastructure.service;

import io.github.elsive2.mediaecho.feedservice.application.service.SubscriptionClient;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
public class SubscriptionClientImpl implements SubscriptionClient {
    @Override
    public List<UUID> getSubscriptions(UUID userId) {
        return List.of();
    }
}
