package io.github.elsive2.mediaecho.feedworker.infrastructure.persistence.cassandra.repository_adapter;

import io.github.elsive2.mediaecho.feedworker.application.repository.FeedRepository;
import io.github.elsive2.mediaecho.feedworker.domain.feed.Feed;
import io.github.elsive2.mediaecho.feedworker.infrastructure.persistence.cassandra.entity.FeedEntity;
import io.github.elsive2.mediaecho.feedworker.infrastructure.persistence.cassandra.repository.CassandraFeedRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public final class FeedRepositoryImpl implements FeedRepository {
    private final CassandraFeedRepository cassandraFeedRepository;

    @Override
    public void batchSave(List<Feed> feeds) {
        Set<FeedEntity> feedEntities = feeds.stream()
                .map(FeedEntity::fromAggregate)
                .collect(Collectors.toSet());

        cassandraFeedRepository.saveAll(feedEntities);
    }
}
