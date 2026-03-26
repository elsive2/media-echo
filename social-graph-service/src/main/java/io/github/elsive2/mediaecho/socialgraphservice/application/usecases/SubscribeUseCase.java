package io.github.elsive2.mediaecho.socialgraphservice.application.usecases;

import io.github.elsive2.mediaecho.socialgraphservice.application.command.SubscribeCommand;
import org.jetbrains.annotations.NotNull;

public interface SubscribeUseCase {
    void handle(@NotNull SubscribeCommand command);
}
