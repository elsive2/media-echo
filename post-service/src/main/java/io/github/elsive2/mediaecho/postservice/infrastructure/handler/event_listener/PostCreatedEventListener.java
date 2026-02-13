package io.github.elsive2.mediaecho.postservice.infrastructure.handler.event_listener;

import io.github.elsive2.mediaecho.postservice.domain.post.Post;
import io.github.elsive2.mediaecho.postservice.domain.post.PostCreatedEvent;
import io.github.elsive2.mediaecho.postservice.infrastructure.persistence.cassandra.entity.OutboxEventEntity;
import io.github.elsive2.mediaecho.postservice.infrastructure.persistence.cassandra.repository.CassandraOutboxEventRepository;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
@RequiredArgsConstructor
public class PostCreatedEventListener {
    private final ObjectMapper objectMapper;
    private final CassandraOutboxEventRepository cassandraOutboxEventRepository;

    @EventListener
    public void handle(@NotNull final PostCreatedEvent event) {
        Post post = event.post();

        String payload = objectMapper.writeValueAsString(post.getId());
        OutboxEventEntity outboxEventEntity = OutboxEventEntity.of(post.getClass(), event.getClass(), payload);

        // TODO: Check atomicity with post
        cassandraOutboxEventRepository.save(outboxEventEntity);
    }
}
