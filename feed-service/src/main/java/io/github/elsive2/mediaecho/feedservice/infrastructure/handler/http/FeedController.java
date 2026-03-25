package io.github.elsive2.mediaecho.feedservice.infrastructure.handler.http;

import io.github.elsive2.mediaecho.feedservice.application.query.FeedQuery;
import io.github.elsive2.mediaecho.feedservice.application.result.FeedResult;
import io.github.elsive2.mediaecho.feedservice.application.usecases.FeedQueryUseCase;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Range;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.UUID;

@RequestMapping("/api/v1/feed")
@RestController
@RequiredArgsConstructor
public class FeedController {
    private final FeedQueryUseCase feedQueryUseCase;

    @GetMapping
    public FeedResult feed(
            @RequestParam @NotNull UUID userId,
            @RequestParam(required = false) @Nullable Instant userCursor,
            @RequestParam(required = false) @Nullable Instant feedCursor,
            @RequestParam(defaultValue = "20") @Range(from = 1, to = 1000) Integer limit
    ) {
        FeedQuery query = new FeedQuery(userId, userCursor, feedCursor, limit);

        return feedQueryUseCase.handle(query);
    }
}
