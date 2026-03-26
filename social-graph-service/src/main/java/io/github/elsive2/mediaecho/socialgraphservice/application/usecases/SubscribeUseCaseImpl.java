package io.github.elsive2.mediaecho.socialgraphservice.application.usecases;

import io.github.elsive2.mediaecho.socialgraphservice.application.command.SubscribeCommand;
import io.github.elsive2.mediaecho.socialgraphservice.application.repository.SubscriptionRepository;
import io.github.elsive2.mediaecho.socialgraphservice.domain.Subscription;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

@RequiredArgsConstructor
public class SubscribeUseCaseImpl implements SubscribeUseCase {
    private final SubscriptionRepository subscriptionRepository;

    @Override
    public void handle(@NotNull SubscribeCommand command) {
        Subscription subscription = Subscription.create(command.followeeId(), command.followerId());

        if (subscriptionRepository.exists(subscription)) {
            throw new IllegalArgumentException("Subscription already exists - " + subscription);
        }

        subscriptionRepository.save(subscription);
    }
}
