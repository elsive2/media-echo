package io.github.elsive2.mediaecho.postservice.infrastructure.config;

import io.github.elsive2.mediaecho.postservice.application.ports.IdGenerator;
import io.github.elsive2.mediaecho.postservice.application.usecases.PostInitUseCase;
import io.github.elsive2.mediaecho.postservice.application.usecases.PostInitUseCaseImpl;
import io.github.elsive2.mediaecho.postservice.infrastructure.persistence.redis.repository.PostUploadIdempRepositoryImpl;
import io.github.elsive2.mediaecho.sharedcontext.service.SnowflakeIdGenerator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PostApplicationConfig {
    @Bean
    public PostInitUseCase postInitUseCase(
            PostUploadIdempRepositoryImpl postUploadIdempRepository
    ) {
        return new PostInitUseCaseImpl(postUploadIdempRepository);
    }


}
