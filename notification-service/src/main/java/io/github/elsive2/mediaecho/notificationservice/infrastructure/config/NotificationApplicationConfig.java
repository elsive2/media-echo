package io.github.elsive2.mediaecho.notificationservice.infrastructure.config;

import io.github.elsive2.mediaecho.notificationservice.application.ports.NotificationRepository;
import io.github.elsive2.mediaecho.notificationservice.application.ports.SubscriptionRepository;
import io.github.elsive2.mediaecho.notificationservice.application.usecases.NotificationCreateCommandUseCase;
import org.jetbrains.annotations.NotNull;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class NotificationApplicationConfig {
    @Bean
    public NotificationCreateCommandUseCase notificationCreateCommandUseCase(
            @NotNull final NotificationRepository notificationRepository,
            @NotNull final SubscriptionRepository subscriptionRepository
    ) {
        return new NotificationCreateCommandUseCase(notificationRepository, subscriptionRepository);
    }
}
