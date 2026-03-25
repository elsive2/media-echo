package io.github.elsive2.mediaecho.feedservice.application.usecases;

import io.github.elsive2.mediaecho.feedservice.application.query.FeedQuery;
import io.github.elsive2.mediaecho.feedservice.application.repository.FeedCelebrityRepository;
import io.github.elsive2.mediaecho.feedservice.application.repository.FeedRepository;
import io.github.elsive2.mediaecho.feedservice.application.result.FeedItemResult;
import io.github.elsive2.mediaecho.feedservice.application.result.FeedResult;
import io.github.elsive2.mediaecho.feedservice.application.service.SubscriptionClient;
import io.github.elsive2.mediaecho.feedservice.domain.feed.Feed;
import io.github.elsive2.mediaecho.feedservice.domain.feed.FeedCelebrity;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
public class FeedQueryUseCaseImpl implements FeedQueryUseCase {
    private final FeedRepository feedRepository;
    private final FeedCelebrityRepository feedCelebrityRepository;
    private final SubscriptionClient subscriptionClient;

    @Override
    public @NotNull FeedResult handle(@NotNull FeedQuery query) {
        List<Feed> preComputedFeed = feedRepository.getByUserId(query.userId(), query.userCursor(), query.limit());
        List<UUID> subscriptions = subscriptionClient.getSubscriptions(query.userId());
        List<FeedCelebrity> celebrityFeed = feedCelebrityRepository.getByCelebrityIds(
                subscriptions,
                query.feedCursor(),
                query.limit()
        );

        List<FeedItemResult> items = new ArrayList<>(query.limit());
        int userIndex = 0;
        int celebrityIndex = 0;
        Instant nextUserCursor = query.userCursor();
        Instant nextFeedCursor = query.feedCursor();

        while (items.size() < query.limit()) {
            Feed nextUserItem = userIndex < preComputedFeed.size() ? preComputedFeed.get(userIndex) : null;
            FeedCelebrity nextCelebrityItem = celebrityIndex < celebrityFeed.size() ? celebrityFeed.get(celebrityIndex) : null;

            if (nextUserItem == null && nextCelebrityItem == null) {
                break;
            }

            if (shouldTakeUser(nextUserItem, nextCelebrityItem)) {
                items.add(FeedItemResult.ofCommon(nextUserItem));
                nextUserCursor = nextUserItem.getCreatedAt();
                userIndex++;
                continue;
            }

            items.add(FeedItemResult.ofCelebrity(nextCelebrityItem));
            nextFeedCursor = nextCelebrityItem.getCreatedAt();
            celebrityIndex++;
        }

        return FeedResult.builder()
                .items(items)
                .nextUserCursor(nextUserCursor)
                .nextFeedCursor(nextFeedCursor)
                .build();
    }

    private boolean shouldTakeUser(@Nullable Feed userFeed, @Nullable FeedCelebrity celebrityFeed) {
        if (userFeed == null) {
            return false;
        }
        if (celebrityFeed == null) {
            return true;
        }

        return !userFeed.getCreatedAt().isBefore(celebrityFeed.getCreatedAt());
    }
}
