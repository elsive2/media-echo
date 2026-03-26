package io.github.elsive2.mediaecho.socialgraphservice.application.command;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

public record SubscribeCommand(
        @NotNull UUID followerId,
        @NotNull UUID followeeId
) {
}
