package io.github.elsive2.mediaecho.feedservice.infrastructure.persistence.cassandra.entity;

import io.github.elsive2.mediaecho.feedservice.domain.feed.FeedCelebrity;
import lombok.*;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.cassandra.core.cql.PrimaryKeyType;
import org.springframework.data.cassandra.core.mapping.PrimaryKey;
import org.springframework.data.cassandra.core.mapping.PrimaryKeyClass;
import org.springframework.data.cassandra.core.mapping.PrimaryKeyColumn;
import org.springframework.data.cassandra.core.mapping.Table;

import java.time.Instant;
import java.util.UUID;

@ToString
@EqualsAndHashCode
@Getter
@Builder(access = AccessLevel.PRIVATE)
@Table("feed_celebrity")
public class FeedCelebrityEntity {
    @PrimaryKey
    private FeedCelebrityKey key;
    private Long postId;
    private Instant updatedAt;

    @NotNull
    public static FeedCelebrityEntity fromAggregate(@NotNull FeedCelebrity aggregate) {
        return FeedCelebrityEntity.builder()
                .key(FeedCelebrityKey.of(aggregate.getCelebrityId().id(), aggregate.getCreatedAt()))
                .postId(aggregate.getPostId().id())
                .updatedAt(aggregate.getUpdatedAi())
                .build();
    }

    @Builder
    @PrimaryKeyClass
    @NoArgsConstructor
    @AllArgsConstructor
    @Data
    public static class FeedCelebrityKey {
        @PrimaryKeyColumn(
                name = "user_id",
                type = PrimaryKeyType.PARTITIONED,
                ordinal = 0
        )
        private UUID celebrityId;

        @PrimaryKeyColumn(
                name = "created_at",
                type = PrimaryKeyType.CLUSTERED,
                ordinal = 1
        )
        private Instant createdAt;

        public static FeedCelebrityKey of(@NotNull UUID celebrityId, @NotNull Instant createdAt) {
            return new FeedCelebrityKey(celebrityId, createdAt);
        }
    }
}
