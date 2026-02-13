package io.github.elsive2.mediaecho.postservice.infrastructure.config;

import io.github.elsive2.mediaecho.postservice.infrastructure.enums.OutboxEventType;
import lombok.Getter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.EnumMap;
import java.util.Map;

@Configuration
@ConfigurationProperties(prefix = "app.outbox")
@Getter
public class OutboxTopicProperties {
    private final Map<OutboxEventType, String> topics = new EnumMap<>(OutboxEventType.class);
}
