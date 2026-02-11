package io.github.elsive2.mediaecho.sharedcontext.infrastructure.service;

import io.github.elsive2.mediaecho.sharedcontext.application.ports.EventBus;
import io.github.elsive2.mediaecho.sharedcontext.domain.event.DomainEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public final class EventBusPublisher implements EventBus {
    private final ApplicationEventPublisher publisher;

    @Override
    public void publish(final DomainEvent event) {
        publisher.publishEvent(event);
    }
}
