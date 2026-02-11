package io.github.elsive2.mediaecho.postservice.application.usecases;

import io.github.elsive2.mediaecho.postservice.application.command.PostCommitCommand;
import io.github.elsive2.mediaecho.postservice.application.result.PostCreatedResult;
import org.jetbrains.annotations.NotNull;

public interface PostCommitUseCase {
    @NotNull
    PostCreatedResult commit(@NotNull final PostCommitCommand command);
}
