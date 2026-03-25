package io.github.elsive2.mediaecho.feedservice.application.usecases;

import io.github.elsive2.mediaecho.feedservice.application.query.FeedQuery;
import io.github.elsive2.mediaecho.feedservice.application.result.FeedResult;
import org.jetbrains.annotations.NotNull;

public interface FeedQueryUseCase {
    @NotNull
    FeedResult handle(@NotNull FeedQuery query);
}
