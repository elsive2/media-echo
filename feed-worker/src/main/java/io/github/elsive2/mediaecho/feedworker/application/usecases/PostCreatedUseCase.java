package io.github.elsive2.mediaecho.feedworker.application.usecases;

import io.github.elsive2.mediaecho.feedworker.application.command.PostCreatedCommand;
import org.jetbrains.annotations.NotNull;

public interface PostCreatedUseCase {
    void handle(@NotNull final PostCreatedCommand command);
}
