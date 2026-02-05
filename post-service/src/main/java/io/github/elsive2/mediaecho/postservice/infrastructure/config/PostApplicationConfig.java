package io.github.elsive2.mediaecho.postservice.infrastructure.config;

import io.github.elsive2.mediaecho.postservice.application.usecases.PostInitUseCase;
import io.github.elsive2.mediaecho.postservice.application.usecases.PostInitUseCaseImpl;
import io.github.elsive2.mediaecho.postservice.infrastructure.persistence.redis.repository.UploadSessionRepositoryImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PostApplicationConfig {
    @Bean
    public PostInitUseCase postInitUseCase(
            UploadSessionRepositoryImpl postUploadIdempRepository
    ) {
        return new PostInitUseCaseImpl(postUploadIdempRepository);
    }


}
