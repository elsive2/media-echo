package io.github.elsive2.mediaecho.sharedcontext.infrastructure.autoconfig;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.convert.DurationUnit;

import java.time.Duration;
import java.time.temporal.ChronoUnit;

@Setter
@Getter
@ConfigurationProperties(prefix = "app.idemp")
public class IdempotencyProperties {
    @DurationUnit(ChronoUnit.SECONDS)
    private Duration ttl = Duration.ofMinutes(5);
    private boolean cache;

}
