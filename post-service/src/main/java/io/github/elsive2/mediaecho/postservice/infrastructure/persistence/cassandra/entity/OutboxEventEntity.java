package io.github.elsive2.mediaecho.postservice.infrastructure.persistence.cassandra.entity;

import io.github.elsive2.mediaecho.postservice.infrastructure.enums.OutboxEventType;
import lombok.*;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.cassandra.core.cql.Ordering;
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
@Table("outbox_events")
public class OutboxEventEntity {
    @PrimaryKey
    private OutboxEventKey key;

    private Long aggregateId;
    private String aggregateType;
    private OutboxEventType eventType;
    private String payload;
    private Instant sentAt;

    @NotNull
    public static OutboxEventEntity of(
            @NotNull Class<?> aggregateType,
            @NotNull OutboxEventType eventType,
            @NotNull String payload
    ) {
        OutboxEventKey key = OutboxEventKey.builder()
                .eventId(UUID.randomUUID())
                .published(false)
                .createdAt(Instant.now())
                .build();

        return OutboxEventEntity.builder()
                .key(key)
                .aggregateType(aggregateType.getName())
                .eventType(eventType)
                .payload(payload)
                .build();
    }

    public void markPublished() {
        key.published = true;
        sentAt = Instant.now();
    }

    @Builder
    @Data
    @AllArgsConstructor
    @PrimaryKeyClass
    public static class OutboxEventKey {
        @PrimaryKeyColumn(
                name = "published",
                type = PrimaryKeyType.PARTITIONED,
                ordinal = 0
        )
        private boolean published;

        @PrimaryKeyColumn(
                name = "created_at",
                type = PrimaryKeyType.CLUSTERED,
                ordinal = 1,
                ordering = Ordering.ASCENDING
        )
        private Instant createdAt;

        @PrimaryKeyColumn(
                name = "event_id",
                type = PrimaryKeyType.CLUSTERED,
                ordinal = 2
        )
        private UUID eventId;
    }
}
