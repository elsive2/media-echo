package io.github.elsive2.mediaecho.postservice.infrastructure.config;

import io.github.elsive2.mediaecho.postservice.application.ports.PrepareUploadService;
import io.github.elsive2.mediaecho.postservice.application.usecases.PostCommitUseCase;
import io.github.elsive2.mediaecho.postservice.application.usecases.PostCommitUseCaseImpl;
import io.github.elsive2.mediaecho.postservice.application.usecases.PostInitUseCase;
import io.github.elsive2.mediaecho.postservice.application.usecases.PostInitUseCaseImpl;
import io.github.elsive2.mediaecho.postservice.infrastructure.persistence.cassandra.adapter_repository.PostRepositoryImpl;
import io.github.elsive2.mediaecho.sharedcontext.application.ports.IdGenerator;
import io.github.elsive2.mediaecho.sharedcontext.infrastructure.service.EventBusPublisher;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PostApplicationConfig {
    @Bean
    public PostInitUseCase postInitUseCase(
            final IdGenerator idGenerator,
            final PrepareUploadService prepareUploadService
    ) {
        return new PostInitUseCaseImpl(idGenerator, prepareUploadService);
    }

    @Bean
    public PostCommitUseCase postCommitUseCase(
            final PrepareUploadService prepareUploadService,
            final PostRepositoryImpl postRepository,
            final EventBusPublisher eventBusPublisher
    ) {
        return new PostCommitUseCaseImpl(prepareUploadService, postRepository, eventBusPublisher);
    }


}
