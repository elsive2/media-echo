package io.github.elsive2.mediaecho.notificationservice.infrastructure.persistence.cassandra.entity;

import io.github.elsive2.mediaecho.notificationservice.domain.Notification;
import io.github.elsive2.mediaecho.notificationservice.domain.NotificationType;
import lombok.*;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.cassandra.core.cql.PrimaryKeyType;
import org.springframework.data.cassandra.core.mapping.PrimaryKey;
import org.springframework.data.cassandra.core.mapping.PrimaryKeyClass;
import org.springframework.data.cassandra.core.mapping.PrimaryKeyColumn;
import org.springframework.data.cassandra.core.mapping.Table;

import java.time.Instant;
import java.util.UUID;

@Getter
@Builder(access = AccessLevel.PRIVATE)
@RequiredArgsConstructor
@Table("notification")
public class NotificationEntity {
    @PrimaryKey
    private NotificationKey key;
    private NotificationType type;
    private String payload;

    @Builder(access = AccessLevel.PRIVATE)
    @PrimaryKeyClass
    @NoArgsConstructor
    @AllArgsConstructor
    @Data
    public static class NotificationKey {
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

        public static NotificationKey of(@NotNull final UUID userId, @NotNull final Instant createdAt) {
            return new NotificationKey(userId, createdAt);
        }
    }

    public static NotificationEntity ofAggregate(@NotNull final Notification aggregate) {
        return NotificationEntity.builder()
                .key(NotificationKey.builder()
                        .userId(aggregate.getRecipientId().id())
                        .createdAt(aggregate.getCreatedAt())
                        .build())
                .type(aggregate.getType())
                .payload(aggregate.getPayload())
                .build();
    }
}
