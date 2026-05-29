package io.github.elsive2.mediaecho.feedworker.infrastructure.handler.kafka_listener;

import io.github.elsive2.mediaecho.feedworker.application.usecases.PostCreatedUseCase;
import io.github.elsive2.mediaecho.sharedcontext.infrastructure.dto.async.PostCreatedAsyncCommand;
import io.github.elsive2.mediaecho.sharedcontext.infrastructure.service.InboxExecutor;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class PostCreatedEventListener {
    private final PostCreatedUseCase useCase;
    private final InboxExecutor inboxExecutor;

    @SneakyThrows
    @KafkaListener(
            topics = "${app.kafka.post-created.topic}",
            groupId = "${app.kafka.consumer-group}"
    )
    public void listen(PostCreatedAsyncCommand event, Acknowledgment ack) {
        inboxExecutor.execute(() -> useCase.handle(event), event);

        ack.acknowledge();
    }
}
