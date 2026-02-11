package io.github.elsive2.mediaecho.postservice.domain.post;

import io.github.elsive2.mediaecho.sharedcontext.dto.DomainEvent;

public record PostCreatedEvent(
        Post post
) implements DomainEvent { }
