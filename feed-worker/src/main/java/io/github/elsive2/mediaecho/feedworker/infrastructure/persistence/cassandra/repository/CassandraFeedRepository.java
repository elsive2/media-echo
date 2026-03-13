package io.github.elsive2.mediaecho.feedworker.infrastructure.persistence.cassandra.repository;

import io.github.elsive2.mediaecho.feedworker.infrastructure.persistence.cassandra.entity.FeedEntity;
import org.springframework.data.cassandra.repository.CassandraRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CassandraFeedRepository extends CassandraRepository<FeedEntity, FeedEntity.FeedKey> {
}
