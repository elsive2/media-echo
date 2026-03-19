package io.github.elsive2.mediaecho.feedworker.infrastructure.handler.kafka_listener;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.elsive2.mediaecho.feedworker.application.command.CelebrityRemovedCommand;
import io.github.elsive2.mediaecho.feedworker.application.usecases.CelebrityRemovedUseCase;
import io.github.elsive2.mediaecho.sharedcontext.infrastructure.service.InboxExecutor;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class CelebrityRemovedEventListener {
    private final ObjectMapper objectMapper;
    private final CelebrityRemovedUseCase useCase;
    private final InboxExecutor inboxExecutor;

    @SneakyThrows
    @KafkaListener(
            topics = "${app.kafka.celebrity-removed.topic}",
            groupId = "${app.kafka.consumer-group}"
    )
    public void listen(String data) {
        CelebrityRemovedCommand command = objectMapper.readValue(data, CelebrityRemovedCommand.class);

        inboxExecutor.execute(() -> useCase.handle(command), data);
    }
}
