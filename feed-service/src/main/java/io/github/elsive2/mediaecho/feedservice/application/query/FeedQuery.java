package io.github.elsive2.mediaecho.feedservice.application.query;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.time.Instant;
import java.util.UUID;

public record FeedQuery(
        @NotNull UUID userId,
        @Nullable Instant userCursor,
        @Nullable Instant feedCursor,
        int limit
) {
}
