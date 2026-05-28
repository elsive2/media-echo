package io.github.elsive2.mediaecho.feedworker.infrastructure.handler.kafka_listener;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.elsive2.mediaecho.feedworker.application.command.PostCreatedCommand;
import io.github.elsive2.mediaecho.feedworker.application.usecases.PostCreatedUseCase;
import io.github.elsive2.mediaecho.sharedcontext.infrastructure.service.InboxExecutor;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class PostCreatedEventListener {
    private final ObjectMapper objectMapper;
    private final PostCreatedUseCase useCase;
    private final InboxExecutor inboxExecutor;

    @SneakyThrows
    @KafkaListener(
            topics = "${app.kafka.post-created.topic}",
            groupId = "${app.kafka.consumer-group}"
    )
    public void listen(String data, Acknowledgment ack) {
        PostCreatedCommand command = objectMapper.readValue(data, PostCreatedCommand.class);

        inboxExecutor.execute(() -> useCase.handle(command), data);

        ack.acknowledge();
    }
}
