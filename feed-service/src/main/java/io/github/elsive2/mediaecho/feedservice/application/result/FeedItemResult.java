package io.github.elsive2.mediaecho.feedservice.application.result;

import io.github.elsive2.mediaecho.feedservice.domain.feed.Feed;
import io.github.elsive2.mediaecho.feedservice.domain.feed.FeedCelebrity;
import lombok.Builder;
import org.jetbrains.annotations.NotNull;

import java.time.Instant;
import java.util.UUID;

@Builder
public record FeedItemResult(
        @NotNull UUID authorId,
        @NotNull Long postId,
        @NotNull Instant createdAt,
        @NotNull FeedItemType type
) {
    @NotNull
    public static FeedItemResult ofCommon(@NotNull Feed feed) {
        return FeedItemResult.builder()
                .authorId(feed.getAuthorId().id())
                .postId(feed.getPostId().id())
                .createdAt(feed.getCreatedAt())
                .type(FeedItemType.COMMON_USER)
                .build();
    }

    @NotNull
    public static FeedItemResult ofCelebrity(@NotNull FeedCelebrity feedCelebrity) {
        return FeedItemResult.builder()
                .authorId(feedCelebrity.getCelebrityId().id())
                .postId(feedCelebrity.getPostId().id())
                .createdAt(feedCelebrity.getCreatedAt())
                .type(FeedItemType.CELEBRITY)
                .build();
    }

    public enum FeedItemType {
        COMMON_USER,
        CELEBRITY
    }
}
