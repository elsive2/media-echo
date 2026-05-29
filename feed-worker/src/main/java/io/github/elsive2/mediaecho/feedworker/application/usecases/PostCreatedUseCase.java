package io.github.elsive2.mediaecho.feedworker.application.usecases;

import io.github.elsive2.mediaecho.feedworker.application.repository.CelebrityRepository;
import io.github.elsive2.mediaecho.feedworker.application.repository.FeedCelebrityRepository;
import io.github.elsive2.mediaecho.feedworker.application.repository.FeedRepository;
import io.github.elsive2.mediaecho.feedworker.application.service.client.SubscriptionClient;
import io.github.elsive2.mediaecho.feedworker.domain.feed.Feed;
import io.github.elsive2.mediaecho.feedworker.domain.feed.FeedCelebrity;
import io.github.elsive2.mediaecho.sharedcontext.application.result.SuccessfulResult;
import io.github.elsive2.mediaecho.sharedcontext.application.usecases.UseCase;
import io.github.elsive2.mediaecho.sharedcontext.infrastructure.dto.async.PostCreatedAsyncCommand;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Slf4j
@RequiredArgsConstructor
public final class PostCreatedUseCase implements UseCase<SuccessfulResult, PostCreatedAsyncCommand> {
    private final SubscriptionClient subscriptionClient;
    private final FeedRepository feedRepository;
    private final CelebrityRepository celebrityRepository;
    private final FeedCelebrityRepository feedCelebrityRepository;

    private static final int BATCH_FEED_LIMIT = 1000;

    @Override
    @NotNull
    public SuccessfulResult handle(@NotNull final PostCreatedAsyncCommand command) {
        if (celebrityRepository.has(command.getUserId())) {
            FeedCelebrity feedCelebrity = FeedCelebrity.of(command.getUserId(), command.getId());
            feedCelebrityRepository.save(feedCelebrity);
            return SuccessfulResult.success();
        }

        List<UUID> users = subscriptionClient.getSubscribersByAuthorId(command.getUserId(), BATCH_FEED_LIMIT);

        while (!users.isEmpty()) {
            List<Feed> feeds = new ArrayList<>();
            for (UUID userId : users) {
                feeds.add(Feed.of(userId, command.getUserId(), command.getId()));
            }
            feedRepository.batchSave(feeds);

            users = subscriptionClient.getSubscribersByAuthorId(command.getUserId(), BATCH_FEED_LIMIT, users.getLast());
        }
        return SuccessfulResult.success();
    }
}
