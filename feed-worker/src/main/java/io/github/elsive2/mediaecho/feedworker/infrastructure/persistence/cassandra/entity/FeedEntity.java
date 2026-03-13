package io.github.elsive2.mediaecho.feedworker.infrastructure.persistence.cassandra.entity;

import lombok.*;
import org.springframework.data.cassandra.core.cql.PrimaryKeyType;
import org.springframework.data.cassandra.core.mapping.PrimaryKey;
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
    }
}
