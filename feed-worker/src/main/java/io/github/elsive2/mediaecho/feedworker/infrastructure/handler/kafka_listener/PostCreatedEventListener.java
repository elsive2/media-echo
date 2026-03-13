package io.github.elsive2.mediaecho.feedworker.infrastructure.handler.kafka_listener;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.elsive2.mediaecho.feedworker.application.command.PostCreatedCommand;
import io.github.elsive2.mediaecho.feedworker.application.usecases.PostCreatedUseCase;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class PostCreatedEventListener {
    private final ObjectMapper objectMapper;
    private final PostCreatedUseCase useCase;

    @SneakyThrows
    @KafkaListener(
            topics = "${app.kafka.post-created.topic}",
            groupId = "${app.kafka.post-created.group}"
    )
    public void listen(String data) {
        PostCreatedCommand command = objectMapper.readValue(data, PostCreatedCommand.class);

        // TODO: Inbox pattern?
        useCase.handle(command);
    }
}
