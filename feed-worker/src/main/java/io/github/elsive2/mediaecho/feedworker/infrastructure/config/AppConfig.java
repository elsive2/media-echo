package io.github.elsive2.mediaecho.feedworker.infrastructure.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.elsive2.mediaecho.feedworker.application.repository.CelebrityRepository;
import io.github.elsive2.mediaecho.feedworker.application.repository.FeedCelebrityRepository;
import io.github.elsive2.mediaecho.feedworker.application.repository.FeedRepository;
import io.github.elsive2.mediaecho.feedworker.application.service.client.SubscriptionClient;
import io.github.elsive2.mediaecho.feedworker.application.usecases.CelebrityAddedUseCase;
import io.github.elsive2.mediaecho.feedworker.application.usecases.CelebrityRemovedUseCase;
import io.github.elsive2.mediaecho.feedworker.application.usecases.PostCreatedUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean
    public ObjectMapper objectMapper() {
        return new ObjectMapper();
    }

    @Bean
    public PostCreatedUseCase postCreatedUseCase(
            SubscriptionClient subscriptionClient,
            FeedRepository feedRepository,
            CelebrityRepository celebrityRepository,
            FeedCelebrityRepository feedCelebrityRepository
    ) {
        return new PostCreatedUseCase(
                subscriptionClient,
                feedRepository,
                celebrityRepository,
                feedCelebrityRepository
        );
    }

    @Bean
    public CelebrityRemovedUseCase celebrityRemovedUseCase(CelebrityRepository celebrityRepository) {
        return new CelebrityRemovedUseCase(celebrityRepository);
    }

    @Bean
    public CelebrityAddedUseCase celebrityAddedUseCase(CelebrityRepository celebrityRepository) {
        return new CelebrityAddedUseCase(celebrityRepository);
    }
}
