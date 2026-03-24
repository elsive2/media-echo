package io.github.elsive2.mediaecho.feedworker.infrastructure.persistence.cassandra.repository;

import io.github.elsive2.mediaecho.feedworker.infrastructure.persistence.cassandra.entity.FeedCelebrityEntity;
import org.springframework.data.cassandra.repository.CassandraRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CassandraFeedCelebrityRepository
        extends CassandraRepository<FeedCelebrityEntity, FeedCelebrityEntity.FeedCelebrityKey> {
}
