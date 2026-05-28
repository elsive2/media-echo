package io.github.elsive2.mediaecho.sharedcontext.infrastructure.autoconfig;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.elsive2.mediaecho.sharedcontext.application.ports.EventBus;
import io.github.elsive2.mediaecho.sharedcontext.application.ports.IdGenerator;
import io.github.elsive2.mediaecho.sharedcontext.application.ports.IdempotencyRepository;
import io.github.elsive2.mediaecho.sharedcontext.application.ports.InboxExecutorDbProvider;
import io.github.elsive2.mediaecho.sharedcontext.infrastructure.service.EventBusPublisher;
import io.github.elsive2.mediaecho.sharedcontext.infrastructure.service.IdempotencyExecutor;
import io.github.elsive2.mediaecho.sharedcontext.infrastructure.service.InboxExecutor;
import io.github.elsive2.mediaecho.sharedcontext.infrastructure.service.SnowflakeIdGenerator;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.annotation.Bean;

@AutoConfiguration
@EnableConfigurationProperties(IdempotencyProperties.class)
public class CommonServicesAutoConfiguration {
    @Bean
    @ConditionalOnMissingBean(IdGenerator.class)
    SnowflakeIdGenerator snowflakeIdGenerator() {
        return new SnowflakeIdGenerator();
    }

    @Bean
    @ConditionalOnMissingBean(EventBus.class)
    EventBusPublisher eventBus(final ApplicationEventPublisher publisher) {
        return new EventBusPublisher(publisher);
    }

    @Bean
    @ConditionalOnBean(InboxExecutorDbProvider.class)
    InboxExecutor idGenerator(InboxExecutorDbProvider dbProvider) {
        return new InboxExecutor(dbProvider);
    }

    @Bean
    @ConditionalOnBean(IdempotencyRepository.class)
    @ConditionalOnMissingBean(IdempotencyExecutor.class)
    IdempotencyExecutor idempotencyExecutor(
            final IdempotencyRepository idempotencyRepository,
            final ObjectMapper objectMapper,
            final IdempotencyProperties properties
    ) {
        return new IdempotencyExecutor(idempotencyRepository, objectMapper, properties);
    }
}
