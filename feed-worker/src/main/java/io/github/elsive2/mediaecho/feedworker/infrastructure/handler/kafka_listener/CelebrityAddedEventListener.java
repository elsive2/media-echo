package io.github.elsive2.mediaecho.feedworker.infrastructure.handler.kafka_listener;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.elsive2.mediaecho.feedworker.application.command.CelebrityAddedCommand;
import io.github.elsive2.mediaecho.feedworker.application.usecases.CelebrityAddedUseCase;
import io.github.elsive2.mediaecho.sharedcontext.infrastructure.service.InboxExecutor;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

/**
 * Event from 'Social service'
 */
@RequiredArgsConstructor
@Component
public class CelebrityAddedEventListener {
    private final ObjectMapper objectMapper;
    private final CelebrityAddedUseCase useCase;
    private final InboxExecutor inboxExecutor;

    @SneakyThrows
    @KafkaListener(
            topics = "${app.kafka.celebrity-added.topic}",
            groupId = "${app.kafka.consumer-group}"
    )
    public void listen(String data) {
        CelebrityAddedCommand command = objectMapper.readValue(data, CelebrityAddedCommand.class);

        inboxExecutor.execute(() -> useCase.handle(command), data);
    }
}
