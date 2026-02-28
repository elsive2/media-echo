package io.github.elsive2.mediaecho.feedworker.application.usecases;

import io.github.elsive2.mediaecho.feedworker.application.command.PostCreatedCommand;
import io.github.elsive2.mediaecho.feedworker.application.service.client.SubscriptionClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;

@Slf4j
@RequiredArgsConstructor
public final class PostCreatedUseCaseImpl implements PostCreatedUseCase {
    private final SubscriptionClient subscriptionClient;

    private final int subscriptionCountChangeStrat;

    public void handle(@NotNull final PostCreatedCommand command) {
        int subscriptionCount = subscriptionClient.getSubscriptionCount(command.userId());

        if (subscriptionCount >= subscriptionCountChangeStrat) {

        } else {

        }
    }
}
