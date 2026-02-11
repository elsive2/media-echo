package io.github.elsive2.mediaecho.postservice.domain.post;

import io.github.elsive2.mediaecho.sharedcontext.domain.event.DomainEvent;
import org.jetbrains.annotations.NotNull;

public record PostCreatedEvent(
        @NotNull Post post
) implements DomainEvent { }
