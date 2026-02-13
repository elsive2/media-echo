package io.github.elsive2.mediaecho.sharedcontext.domain.aggregate;

import io.github.elsive2.mediaecho.sharedcontext.domain.event.DomainEvent;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

public abstract class AggregateRoot {
    private final List<DomainEvent> events = new ArrayList<>();

    public List<DomainEvent> pullEvents() {
        List<DomainEvent> domainEvents = List.copyOf(events);
        events.clear();
        return domainEvents;
    }

    public <T extends DomainEvent> Optional<T> pullEvent(Class<T> type) {
        Iterator<DomainEvent> it = events.iterator();
        while (it.hasNext()) {
            DomainEvent event = it.next();
            if (type.isInstance(event)) {
                it.remove();
                return Optional.of(type.cast(event));
            }
        }
        return Optional.empty();
    }

    protected void addEvent(final DomainEvent event) {
        events.add(event);
    }
}
