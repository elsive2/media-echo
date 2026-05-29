package io.github.elsive2.mediaecho.notificationservice.domain;

import io.github.elsive2.mediaecho.sharedcontext.domain.event.DomainEvent;
import org.jetbrains.annotations.NotNull;

public record NotificationCreatedEvent(
        @NotNull Notification notification
) implements DomainEvent {
}
