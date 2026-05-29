package io.github.elsive2.mediaecho.notificationservice.application.usecases;

import io.github.elsive2.mediaecho.notificationservice.application.command.NotificationCreateCommand;
import io.github.elsive2.mediaecho.notificationservice.application.ports.NotificationRepository;
import io.github.elsive2.mediaecho.notificationservice.application.ports.SubscriptionRepository;
import io.github.elsive2.mediaecho.notificationservice.domain.Notification;
import io.github.elsive2.mediaecho.sharedcontext.application.result.SuccessfulResult;
import io.github.elsive2.mediaecho.sharedcontext.application.usecases.UseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;

import java.util.List;

@Slf4j
@RequiredArgsConstructor
public class NotificationCreateCommandUseCase implements UseCase<SuccessfulResult, NotificationCreateCommand> {
    private final NotificationRepository notificationRepository;
    private final SubscriptionRepository subscriptionRepository;

    @Override
    public @NotNull SuccessfulResult handle(@NotNull NotificationCreateCommand command) {
        log.info("Got notification create command: {}", command);
        subscriptionRepository.scanSubscriberIds(command.userId(), batch -> {
            List<Notification> notifications = batch.stream()
                    .map(subscriberId -> Notification.create(command.type(), subscriberId, command.payload()))
                    .toList();

            log.debug("Got {} notifications", notifications.size());
            notificationRepository.saveAll(notifications);
        });

        return SuccessfulResult.success();
    }
}
