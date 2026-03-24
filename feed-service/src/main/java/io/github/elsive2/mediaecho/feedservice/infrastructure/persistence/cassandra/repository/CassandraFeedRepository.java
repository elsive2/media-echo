package io.github.elsive2.mediaecho.feedservice.infrastructure.persistence.cassandra.repository;

import io.github.elsive2.mediaecho.feedservice.infrastructure.persistence.cassandra.entity.FeedEntity;
import org.springframework.data.cassandra.repository.CassandraRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Repository
public interface CassandraFeedRepository extends CassandraRepository<FeedEntity, FeedEntity.FeedKey> {
    List<FeedEntity> findByKeyUserIdAndKeyCreatedAtLessThanOrderByKeyCreatedAtDesc(
            UUID userId,
            Instant createdAt,
            Pageable pageable
    );

    List<FeedEntity> findByKeyUserIdOrderByKeyCreatedAtDesc(
            UUID userId,
            Pageable pageable
    );
}
