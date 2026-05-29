package io.github.elsive2.mediaecho.notificationservice.application.ports;

import io.github.elsive2.mediaecho.notificationservice.domain.Notification;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public interface NotificationRepository {
    void save(@NotNull Notification notification);

    void saveAll(@NotNull List<Notification> notifications);
}
