package io.github.elsive2.mediaecho.sharedcontext.autoconfig;

import io.github.elsive2.mediaecho.sharedcontext.exception.GlobalExceptionHandler;
import io.github.elsive2.mediaecho.sharedcontext.service.SnowflakeIdGenerator;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;

@AutoConfiguration
public class CommonServicesAutoConfiguration {
    @Bean
    @ConditionalOnMissingBean(SnowflakeIdGenerator.class)
    SnowflakeIdGenerator snowflakeIdGenerator() {
        return new SnowflakeIdGenerator();
    }
}
