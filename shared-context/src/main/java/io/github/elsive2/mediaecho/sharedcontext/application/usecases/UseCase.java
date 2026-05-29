package io.github.elsive2.mediaecho.sharedcontext.application.usecases;

import io.github.elsive2.mediaecho.sharedcontext.application.command.Command;
import io.github.elsive2.mediaecho.sharedcontext.application.result.UseCaseResult;
import org.jetbrains.annotations.NotNull;

public interface UseCase<R extends UseCaseResult, C extends Command> {
    @NotNull
    R handle(@NotNull final C command);
}
