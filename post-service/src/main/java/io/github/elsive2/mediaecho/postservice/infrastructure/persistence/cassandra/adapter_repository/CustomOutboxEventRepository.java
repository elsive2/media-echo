package io.github.elsive2.mediaecho.postservice.infrastructure.persistence.cassandra.adapter_repository;

import io.github.elsive2.mediaecho.postservice.infrastructure.persistence.cassandra.entity.OutboxEventEntity;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.cassandra.core.CassandraTemplate;
import org.springframework.data.cassandra.core.InsertOptions;
import org.springframework.stereotype.Component;

import java.time.Duration;

@RequiredArgsConstructor
@Component
public final class CustomOutboxEventRepository {
    private final CassandraTemplate cassandraTemplate;

    @Value("${app.outbox.ttl.days:14}")
    private long ttlDays;

    public void markPublished(@NotNull final OutboxEventEntity outboxEvent) {
        cassandraTemplate.delete(outboxEvent);

        outboxEvent.markPublished();

        InsertOptions options = InsertOptions.builder()
                .ttl(Duration.ofDays(ttlDays))
                .build();

        cassandraTemplate.insert(outboxEvent, options);
    }
}
