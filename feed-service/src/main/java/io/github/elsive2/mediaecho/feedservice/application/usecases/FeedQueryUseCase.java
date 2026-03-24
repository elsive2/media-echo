package io.github.elsive2.mediaecho.feedservice.application.usecases;

import io.github.elsive2.mediaecho.feedservice.application.query.FeedQuery;
import org.jetbrains.annotations.NotNull;

public interface FeedQueryUseCase {
    void handle(@NotNull FeedQuery query);
}
