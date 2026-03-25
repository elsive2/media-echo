package io.github.elsive2.mediaecho.feedservice.infrastructure.persistence.cassandra.repository;

import io.github.elsive2.mediaecho.feedservice.infrastructure.persistence.cassandra.entity.FeedCelebrityEntity;
import org.springframework.data.cassandra.repository.CassandraRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Repository
public interface CassandraFeedCelebrityRepository
        extends CassandraRepository<FeedCelebrityEntity, FeedCelebrityEntity.FeedCelebrityKey> {
    List<FeedCelebrityEntity> findByKeyCelebrityIdAndKeyCreatedAtLessThanOrderByKeyCreatedAtDesc(
            UUID celebrityId,
            Instant createdAt,
            Pageable pageable
    );

    List<FeedCelebrityEntity> findByKeyCelebrityIdOrderByKeyCreatedAtDesc(
            UUID celebrityId,
            Pageable pageable
    );
}
