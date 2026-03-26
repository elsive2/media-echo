package io.github.elsive2.mediaecho.socialgraphservice.infrastructure.config;

import io.github.elsive2.mediaecho.socialgraphservice.application.repository.SubscriptionRepository;
import io.github.elsive2.mediaecho.socialgraphservice.application.usecases.SubscribeUseCase;
import io.github.elsive2.mediaecho.socialgraphservice.application.usecases.SubscribeUseCaseImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean
    public SubscribeUseCase getSubscribeUseCase(
            SubscriptionRepository subscriptionRepository
    ) {
        return new SubscribeUseCaseImpl(subscriptionRepository);
    }
}
