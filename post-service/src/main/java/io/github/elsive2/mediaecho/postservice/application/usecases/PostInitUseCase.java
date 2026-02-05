package io.github.elsive2.mediaecho.postservice.application.usecases;

import io.github.elsive2.mediaecho.postservice.application.command.PostInitCommand;
import io.github.elsive2.mediaecho.postservice.application.result.PostInitResult;
import org.jetbrains.annotations.NotNull;

public interface PostInitUseCase {
    @NotNull
    PostInitResult handle(@NotNull final PostInitCommand command);
}
