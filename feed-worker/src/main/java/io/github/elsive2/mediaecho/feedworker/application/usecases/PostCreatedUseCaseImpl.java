package io.github.elsive2.mediaecho.feedworker.application.usecases;

import io.github.elsive2.mediaecho.feedworker.application.command.PostCreatedCommand;
import io.github.elsive2.mediaecho.feedworker.application.repository.CelebrityRepository;
import io.github.elsive2.mediaecho.feedworker.application.repository.FeedCelebrityRepository;
import io.github.elsive2.mediaecho.feedworker.application.repository.FeedRepository;
import io.github.elsive2.mediaecho.feedworker.application.service.client.SubscriptionClient;
import io.github.elsive2.mediaecho.feedworker.domain.feed.Feed;
import io.github.elsive2.mediaecho.feedworker.domain.feed.FeedCelebrity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Slf4j
@RequiredArgsConstructor
public final class PostCreatedUseCaseImpl implements PostCreatedUseCase {
    private final SubscriptionClient subscriptionClient;
    private final FeedRepository feedRepository;
    private final CelebrityRepository celebrityRepository;
    private final FeedCelebrityRepository feedCelebrityRepository;

    private static final int BATCH_FEED_LIMIT = 1000;

    @Override
    public void handle(@NotNull final PostCreatedCommand command) {
        // Fan-out strategy
        if (celebrityRepository.has(command.authorId())) {
            List<UUID> users = subscriptionClient.getSubscribersByAuthorId(command.authorId(), BATCH_FEED_LIMIT);

            while (!users.isEmpty()) {
                List<Feed> feeds = new ArrayList<>();
                for (UUID userId : users) {
                    feeds.add(Feed.of(userId, command.authorId(), command.postId()));
                }
                feedRepository.batchSave(feeds);

                users = subscriptionClient.getSubscribersByAuthorId(command.authorId(), BATCH_FEED_LIMIT, users.getLast());
            }
        } else {
            UUID celebrityId = command.authorId();

            FeedCelebrity feedCelebrity = FeedCelebrity.of(celebrityId, command.postId());

            feedCelebrityRepository.save(feedCelebrity);
        }
    }
}
