package io.github.elsive2.mediaecho.feedworker.application.usecases;

import io.github.elsive2.mediaecho.feedworker.application.command.CelebrityRemovedCommand;
import org.jetbrains.annotations.NotNull;

public interface CelebrityRemovedUseCase {
    void handle(@NotNull final CelebrityRemovedCommand command);
}
