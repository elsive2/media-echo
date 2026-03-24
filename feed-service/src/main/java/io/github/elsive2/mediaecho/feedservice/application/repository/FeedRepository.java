package io.github.elsive2.mediaecho.feedservice.application.repository;

import io.github.elsive2.mediaecho.feedservice.domain.feed.Feed;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public interface FeedRepository {
    @NotNull
    List<Feed> getByUserId(@NotNull UUID userId, @Nullable Instant cursor, int limit);
}
