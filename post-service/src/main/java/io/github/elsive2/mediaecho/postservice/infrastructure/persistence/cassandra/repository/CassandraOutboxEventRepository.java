package io.github.elsive2.mediaecho.postservice.infrastructure.persistence.cassandra.repository;

import io.github.elsive2.mediaecho.postservice.infrastructure.persistence.cassandra.entity.OutboxEventEntity;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.cassandra.repository.CassandraRepository;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface CassandraOutboxEventRepository
        extends CassandraRepository<OutboxEventEntity, OutboxEventEntity.OutboxEventKey> {
    @NotNull
    List<OutboxEventEntity> findByKeyPublishedFalse(@NotNull Pageable pageable);
}
