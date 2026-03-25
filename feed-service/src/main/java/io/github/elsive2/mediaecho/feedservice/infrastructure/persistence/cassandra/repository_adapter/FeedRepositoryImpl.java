package io.github.elsive2.mediaecho.feedservice.infrastructure.persistence.cassandra.repository_adapter;

import io.github.elsive2.mediaecho.feedservice.application.repository.FeedRepository;
import io.github.elsive2.mediaecho.feedservice.domain.feed.Feed;
import io.github.elsive2.mediaecho.feedservice.infrastructure.persistence.cassandra.entity.FeedEntity;
import io.github.elsive2.mediaecho.feedservice.infrastructure.persistence.cassandra.repository.CassandraFeedRepository;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.springframework.data.cassandra.core.query.CassandraPageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public final class FeedRepositoryImpl implements FeedRepository {
    private final CassandraFeedRepository cassandraFeedRepository;

    @Override
    public List<Feed> getByUserId(@NotNull UUID userId, @Nullable Instant cursor, int limit) {
        Pageable pageable = CassandraPageRequest.of(0, limit);

        List<FeedEntity> entities;
        if (cursor != null) {
            entities = cassandraFeedRepository.findByKeyUserIdAndKeyCreatedAtLessThanOrderByKeyCreatedAtDesc(userId, cursor, pageable);
        } else {
            entities = cassandraFeedRepository.findByKeyUserIdOrderByKeyCreatedAtDesc(userId, pageable);
        }

        return entities
                .stream()
                .map(entity -> Feed.restore(
                        entity.getKey().getUserId(),
                        entity.getAuthorId(),
                        entity.getPostId(),
                        entity.getKey().getCreatedAt(),
                        entity.getUpdatedAt()
                ))
                .collect(Collectors.toList());
    }
}
