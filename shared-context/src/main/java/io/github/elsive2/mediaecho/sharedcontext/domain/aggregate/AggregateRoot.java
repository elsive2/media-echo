package io.github.elsive2.mediaecho.sharedcontext.domain.aggregate;

import io.github.elsive2.mediaecho.sharedcontext.domain.event.DomainEvent;

import java.util.ArrayList;
import java.util.List;

public abstract class AggregateRoot {
    private final List<DomainEvent> events = new ArrayList<>();

    public List<DomainEvent> pullEvents() {
        List<DomainEvent> domainEvents = List.copyOf(events);
        events.clear();
        return domainEvents;
    }

    protected void addEvent(final DomainEvent event) {
        events.add(event);
    }
}
