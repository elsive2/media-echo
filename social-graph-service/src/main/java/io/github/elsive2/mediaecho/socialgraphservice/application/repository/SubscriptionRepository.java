package io.github.elsive2.mediaecho.socialgraphservice.application.repository;

import io.github.elsive2.mediaecho.socialgraphservice.domain.Subscription;

public interface SubscriptionRepository {
    void save(Subscription subscription);

    boolean exists(Subscription subscription);
}
