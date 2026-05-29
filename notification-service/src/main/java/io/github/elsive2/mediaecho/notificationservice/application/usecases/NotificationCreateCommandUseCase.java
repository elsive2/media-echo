package io.github.elsive2.mediaecho.notificationservice.application.usecases;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.elsive2.mediaecho.notificationservice.application.ports.NotificationRepository;
import io.github.elsive2.mediaecho.notificationservice.application.ports.SubscriptionRepository;
import io.github.elsive2.mediaecho.notificationservice.domain.Notification;
import io.github.elsive2.mediaecho.notificationservice.domain.NotificationType;
import io.github.elsive2.mediaecho.sharedcontext.application.result.SuccessfulResult;
import io.github.elsive2.mediaecho.sharedcontext.application.usecases.UseCase;
import io.github.elsive2.mediaecho.sharedcontext.infrastructure.dto.async.PostCreatedAsyncCommand;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;

import java.util.List;

@Slf4j
@RequiredArgsConstructor
public class NotificationCreateCommandUseCase implements UseCase<SuccessfulResult, PostCreatedAsyncCommand> {
    private final NotificationRepository notificationRepository;
    private final SubscriptionRepository subscriptionRepository;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @SneakyThrows
    @Override
    public @NotNull SuccessfulResult handle(@NotNull PostCreatedAsyncCommand command) {
        log.info("Got notification create command: {}", command);
        final String payload = objectMapper.writeValueAsString(command);

        subscriptionRepository.scanSubscriberIds(command.getUserId(), batch -> {
            List<Notification> notifications = batch.stream()
                    .map(subscriberId -> Notification.create(NotificationType.POST_CREATED, subscriberId, payload))
                    .toList();

            log.debug("Got {} notifications", notifications.size());
            notificationRepository.saveAll(notifications);
        });

        return SuccessfulResult.success();
    }
}
