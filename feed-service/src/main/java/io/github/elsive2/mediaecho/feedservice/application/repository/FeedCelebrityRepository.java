package io.github.elsive2.mediaecho.feedservice.application.repository;

import io.github.elsive2.mediaecho.feedservice.domain.feed.FeedCelebrity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public interface FeedCelebrityRepository {
    @NotNull
    List<FeedCelebrity> getByCelebrityIds(@NotNull List<UUID> celebrityIds, @Nullable Instant cursor, int limit);
}
