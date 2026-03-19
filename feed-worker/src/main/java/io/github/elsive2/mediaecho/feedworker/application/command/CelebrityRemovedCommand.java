package io.github.elsive2.mediaecho.feedworker.application.command;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

public record CelebrityRemovedCommand(
        @NotNull UUID userId
) {
}
