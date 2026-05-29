package io.github.elsive2.mediaecho.notificationservice.application.command;

import io.github.elsive2.mediaecho.notificationservice.domain.NotificationType;
import io.github.elsive2.mediaecho.sharedcontext.application.command.Command;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

public record NotificationCreateCommand(
        @NotNull NotificationType type,
        @NotNull UUID userId,
        @NotNull String payload
) implements Command {
}
