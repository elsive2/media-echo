package io.github.elsive2.mediaecho.socialgraphservice.infrastructure.persistence.postgres.repository_adapter;

import io.github.elsive2.mediaecho.socialgraphservice.application.repository.SubscriptionRepository;
import io.github.elsive2.mediaecho.socialgraphservice.domain.Subscription;
import io.github.elsive2.mediaecho.socialgraphservice.infrastructure.persistence.postgres.entity.SubscriptionEntity;
import io.github.elsive2.mediaecho.socialgraphservice.infrastructure.persistence.postgres.entity.SubscriptionEntityId;
import io.github.elsive2.mediaecho.socialgraphservice.infrastructure.persistence.postgres.repository.PostgresSubscriptionRepository;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public final class SubscriptionRepositoryImpl implements SubscriptionRepository {
    private final PostgresSubscriptionRepository postgresSubscriptionRepository;

    @Override
    public void save(Subscription subscription) {
        postgresSubscriptionRepository.save(fromAggregateToEntity(subscription));
    }

    @Override
    public boolean exists(Subscription subscription) {
        return postgresSubscriptionRepository.existsById(fromAggregateToEntityId(subscription));
    }

    @NotNull
    private SubscriptionEntity fromAggregateToEntity(@NotNull Subscription subscription) {
        return SubscriptionEntity.builder()
                .id(fromAggregateToEntityId(subscription))
                .createdAt(subscription.getCreatedAt())
                .build();
    }

    @NotNull
    private SubscriptionEntityId fromAggregateToEntityId(@NotNull Subscription subscription) {
        return SubscriptionEntityId.builder()
                .followeeId(subscription.getSubscriptionId().followeeId())
                .followerId(subscription.getSubscriptionId().followerId())
                .build();
    }
}
