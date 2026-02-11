package io.github.elsive2.mediaecho.sharedcontext.application.ports;

import io.github.elsive2.mediaecho.sharedcontext.domain.event.DomainEvent;
import org.springframework.context.ApplicationEventPublisher;

public interface EventBus {
    void publish(final DomainEvent event);
}
