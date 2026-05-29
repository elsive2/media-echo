package io.github.elsive2.mediaecho.notificationservice.infrastructure.handler.kafka_listener;

import io.github.elsive2.mediaecho.notificationservice.application.usecases.NotificationCreateCommandUseCase;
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
    private final InboxExecutor inboxExecutor;
    private final NotificationCreateCommandUseCase useCase;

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
