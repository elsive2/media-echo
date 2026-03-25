package io.github.elsive2.mediaecho.feedservice.application.result;

import lombok.Builder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.time.Instant;
import java.util.List;

@Builder
public record FeedResult(
        @NotNull List<FeedItemResult> items,
        @Nullable Instant nextUserCursor,
        @Nullable Instant nextFeedCursor
) {
}
