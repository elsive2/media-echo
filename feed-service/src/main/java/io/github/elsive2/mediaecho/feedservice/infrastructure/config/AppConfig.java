package io.github.elsive2.mediaecho.feedservice.infrastructure.config;

import io.github.elsive2.mediaecho.feedservice.application.repository.FeedCelebrityRepository;
import io.github.elsive2.mediaecho.feedservice.application.repository.FeedRepository;
import io.github.elsive2.mediaecho.feedservice.application.service.SubscriptionClient;
import io.github.elsive2.mediaecho.feedservice.application.usecases.FeedQueryUseCase;
import io.github.elsive2.mediaecho.feedservice.application.usecases.FeedQueryUseCaseImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean
    public FeedQueryUseCase feedQueryUseCase(
            FeedRepository feedRepository,
            FeedCelebrityRepository feedCelebrityRepository,
            SubscriptionClient subscriptionClient
    ) {
        return new FeedQueryUseCaseImpl(feedRepository, feedCelebrityRepository, subscriptionClient);
    }
}
