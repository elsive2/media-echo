package io.github.elsive2.mediaecho.feedworker.application.usecases;

import io.github.elsive2.mediaecho.feedworker.application.command.CelebrityAddedCommand;
import org.jetbrains.annotations.NotNull;

public interface CelebrityAddedUseCase {
    void handle(@NotNull final CelebrityAddedCommand command);
}
