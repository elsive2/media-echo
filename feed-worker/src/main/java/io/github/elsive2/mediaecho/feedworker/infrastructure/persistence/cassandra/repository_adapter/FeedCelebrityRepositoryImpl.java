package io.github.elsive2.mediaecho.feedworker.infrastructure.persistence.cassandra.repository_adapter;

import io.github.elsive2.mediaecho.feedworker.application.repository.FeedCelebrityRepository;
import io.github.elsive2.mediaecho.feedworker.domain.feed.FeedCelebrity;
import io.github.elsive2.mediaecho.feedworker.infrastructure.persistence.cassandra.entity.FeedCelebrityEntity;
import io.github.elsive2.mediaecho.feedworker.infrastructure.persistence.cassandra.repository.CassandraFeedCelebrityRepository;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public final class FeedCelebrityRepositoryImpl implements FeedCelebrityRepository {
    private final CassandraFeedCelebrityRepository cassandraFeedCelebrityRepository;

    @Override
    public void save(@NotNull FeedCelebrity feedCelebrity) {
        FeedCelebrityEntity aggregate = FeedCelebrityEntity.fromAggregate(feedCelebrity);
        cassandraFeedCelebrityRepository.save(aggregate);
    }
}
