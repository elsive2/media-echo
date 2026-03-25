package io.github.elsive2.mediaecho.feedservice.application.service;

import java.util.List;
import java.util.UUID;

public interface SubscriptionClient {

    List<UUID> getSubscriptions(UUID userId);
}
