package io.github.elsive2.mediaecho.postservice.application.usecases;

import io.github.elsive2.mediaecho.postservice.application.command.PostCommitCommand;
import io.github.elsive2.mediaecho.postservice.application.result.PostCreatedResult;
import io.github.elsive2.mediaecho.postservice.infrastructure.persistence.cassandra.entity.PostEntity;
import org.jetbrains.annotations.NotNull;

public interface PostCommitUseCase {
    @NotNull
    PostCreatedResult commit(@NotNull final PostCommitCommand command);
}
