package io.github.elsive2.mediaecho.postservice.infrastructure.handler.scheduler;

import io.github.elsive2.mediaecho.postservice.infrastructure.config.OutboxTopicProperties;
import io.github.elsive2.mediaecho.postservice.infrastructure.persistence.cassandra.adapter_repository.CustomOutboxEventRepository;
import io.github.elsive2.mediaecho.postservice.infrastructure.persistence.cassandra.entity.OutboxEventEntity;
import io.github.elsive2.mediaecho.postservice.infrastructure.persistence.cassandra.repository.CassandraOutboxEventRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.concurrent.TimeUnit;

@Slf4j
@RequiredArgsConstructor
@Component
public class OutboxEventScheduler {
    public static final int MAX_EVENT_SIZE = 100;

    private final CassandraOutboxEventRepository outboxEventRepository;
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final OutboxTopicProperties outboxTopicProperties;
    private final CustomOutboxEventRepository customOutboxEventRepository;

    @Scheduled(
            fixedDelayString = "${app.scheduler.outbox-event.minutes:2}",
            timeUnit = TimeUnit.MINUTES
    )
    public void scheduler() {
        PageRequest pageable = PageRequest.of(0, MAX_EVENT_SIZE);
        List<OutboxEventEntity> outboxEvents = outboxEventRepository.findByKeyPublishedFalse(pageable);

        for (OutboxEventEntity outboxEvent : outboxEvents) {
            try {
                String topic = outboxTopicProperties.getTopics().get(outboxEvent.getEventType());

                kafkaTemplate.send(
                        topic,
                        String.valueOf(outboxEvent.getAggregateId()),
                        outboxEvent.getPayload()
                ).get();


                customOutboxEventRepository.markPublished(outboxEvent);
            } catch (Exception ex) {
                log.error("Something went wrong on kafka sending", ex);
                break; // back pressure
            }
        }
    }
}
