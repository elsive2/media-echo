package io.github.elsive2.mediaecho.feedservice.infrastructure.persistence.cassandra.entity;

import io.github.elsive2.mediaecho.feedservice.domain.feed.Feed;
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
@Table("feed")
public class FeedEntity {
    @PrimaryKey
    private FeedKey key;
    private Long postId;
    private UUID authorId;
    private Instant updatedAt;

    @NotNull
    public static FeedEntity fromAggregate(@NotNull Feed aggregate) {
        return FeedEntity.builder()
                .key(FeedKey.of(aggregate.getUserId().id(), aggregate.getCreatedAt()))
                .postId(aggregate.getPostId().id())
                .authorId(aggregate.getAuthorId().id())
                .updatedAt(aggregate.getUpdatedAi())
                .build();
    }

    @Builder
    @PrimaryKeyClass
    @NoArgsConstructor
    @AllArgsConstructor
    @Data
    public static class FeedKey {
        @PrimaryKeyColumn(
                name = "user_id",
                type = PrimaryKeyType.PARTITIONED,
                ordinal = 0
        )
        private UUID userId;

        @PrimaryKeyColumn(
                name = "created_at",
                type = PrimaryKeyType.CLUSTERED,
                ordinal = 1
        )
        private Instant createdAt;

        public static FeedKey of(@NotNull UUID userId, @NotNull Instant createdAt) {
            return new FeedKey(userId, createdAt);
        }
    }
}
