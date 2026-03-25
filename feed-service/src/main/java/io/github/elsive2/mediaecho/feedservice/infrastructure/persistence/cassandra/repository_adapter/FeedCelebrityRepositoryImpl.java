package io.github.elsive2.mediaecho.feedservice.infrastructure.persistence.cassandra.repository_adapter;

import io.github.elsive2.mediaecho.feedservice.application.repository.FeedCelebrityRepository;
import io.github.elsive2.mediaecho.feedservice.domain.feed.FeedCelebrity;
import io.github.elsive2.mediaecho.feedservice.infrastructure.persistence.cassandra.entity.FeedCelebrityEntity;
import io.github.elsive2.mediaecho.feedservice.infrastructure.persistence.cassandra.repository.CassandraFeedCelebrityRepository;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.springframework.data.cassandra.core.query.CassandraPageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@Component
public final class FeedCelebrityRepositoryImpl implements FeedCelebrityRepository {
    private final CassandraFeedCelebrityRepository cassandraFeedCelebrityRepository;

    @Override
    public @NotNull List<FeedCelebrity> getByCelebrityIds(
            @NotNull List<UUID> celebrityIds,
            @Nullable Instant cursor,
            int limit
    ) {
        if (celebrityIds.isEmpty()) {
            return List.of();
        }

        Pageable pageable = CassandraPageRequest.of(0, limit);

        return celebrityIds.stream()
                .distinct()
                .flatMap(celebrityId -> getPageByCelebrityId(celebrityId, cursor, pageable).stream())
                .map(this::toAggregate)
                .sorted(Comparator.comparing(FeedCelebrity::getCreatedAt).reversed())
                .limit(limit)
                .toList();
    }

    private @NotNull List<FeedCelebrityEntity> getPageByCelebrityId(
            @NotNull UUID celebrityId,
            @Nullable Instant cursor,
            @NotNull Pageable pageable
    ) {
        if (cursor != null) {
            return cassandraFeedCelebrityRepository.findByKeyCelebrityIdAndKeyCreatedAtLessThanOrderByKeyCreatedAtDesc(
                    celebrityId,
                    cursor,
                    pageable
            );
        }

        return cassandraFeedCelebrityRepository.findByKeyCelebrityIdOrderByKeyCreatedAtDesc(celebrityId, pageable);
    }

    private @NotNull FeedCelebrity toAggregate(@NotNull FeedCelebrityEntity entity) {
        return FeedCelebrity.restore(
                entity.getKey().getCelebrityId(),
                entity.getPostId(),
                entity.getKey().getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}
