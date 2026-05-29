package io.github.elsive2.mediaecho.notificationservice.infrastructure.persistence.cassandra.repository;

import io.github.elsive2.mediaecho.notificationservice.infrastructure.persistence.cassandra.entity.NotificationEntity;
import org.springframework.data.cassandra.repository.CassandraRepository;

public interface CassandraNotificationRepository
        extends CassandraRepository<NotificationEntity, NotificationEntity.NotificationKey> {
}
