package io.github.elsive2.mediaecho.notificationservice.domain;

import io.github.elsive2.mediaecho.sharedcontext.domain.aggregate.AggregateRoot;
import io.github.elsive2.mediaecho.sharedcontext.domain.aggregate.UserId;
import lombok.*;
import org.jetbrains.annotations.NotNull;

import java.time.Instant;
import java.util.UUID;

@ToString
@EqualsAndHashCode(callSuper = false)
@Builder(access = AccessLevel.PRIVATE)
@RequiredArgsConstructor
@Getter
public final class Notification extends AggregateRoot {
    private final NotificationId id;
    private final NotificationType type;
    private final UserId recipientId;
    private final String payload;
    private final Instant createdAt;

    public static Notification create(
            @NotNull final NotificationType type,
            @NotNull final UUID recipientId,
            @NotNull final String payload
    ) {
        Notification notification = Notification.builder()
                .id(new NotificationId(UUID.randomUUID()))
                .type(type)
                .recipientId(new UserId(recipientId))
                .payload(payload)
                .createdAt(Instant.now())
                .build();

        notification.addEvent(new NotificationCreatedEvent(notification));

        return notification;
    }
}
