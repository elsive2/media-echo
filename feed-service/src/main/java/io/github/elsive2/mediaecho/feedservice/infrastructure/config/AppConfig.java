package io.github.elsive2.mediaecho.feedservice.infrastructure.config;

import io.github.elsive2.mediaecho.feedservice.application.usecases.FeedQueryUseCase;
import io.github.elsive2.mediaecho.feedservice.application.usecases.FeedQueryUseCaseImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean
    public FeedQueryUseCase feedQueryUseCase() {
        return new FeedQueryUseCaseImpl();
    }
}
