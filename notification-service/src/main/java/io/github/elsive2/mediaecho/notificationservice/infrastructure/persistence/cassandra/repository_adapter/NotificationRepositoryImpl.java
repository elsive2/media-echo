package io.github.elsive2.mediaecho.notificationservice.infrastructure.persistence.cassandra.repository_adapter;

import io.github.elsive2.mediaecho.notificationservice.application.ports.NotificationRepository;
import io.github.elsive2.mediaecho.notificationservice.domain.Notification;
import io.github.elsive2.mediaecho.notificationservice.infrastructure.persistence.cassandra.entity.NotificationEntity;
import io.github.elsive2.mediaecho.notificationservice.infrastructure.persistence.cassandra.repository.CassandraNotificationRepository;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Repository;

import java.util.List;

@RequiredArgsConstructor
@Repository
public class NotificationRepositoryImpl implements NotificationRepository {
    private final CassandraNotificationRepository cassandraNotificationRepository;

    @Override
    public void saveAll(@NotNull List<Notification> notifications) {
        cassandraNotificationRepository.saveAll(
                notifications.stream()
                        .map(NotificationEntity::ofAggregate)
                        .toList()
        );
    }
}
