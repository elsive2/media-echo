package io.github.elsive2.mediaecho.postservice.infrastructure.handler.event_listener;

import io.github.elsive2.mediaecho.postservice.domain.post.PostCreatedEvent;
import io.micrometer.core.instrument.MeterRegistry;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PostMetricsEventListener {
    private final MeterRegistry meterRegistry;

    @EventListener
    public void on(PostCreatedEvent event) {
        meterRegistry.counter(
                "posts_created_total",
                "source", "post-service"
        ).increment();
    }
}
