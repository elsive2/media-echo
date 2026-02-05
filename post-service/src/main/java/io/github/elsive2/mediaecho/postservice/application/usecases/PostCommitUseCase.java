package io.github.elsive2.mediaecho.postservice.application.usecases;

import io.github.elsive2.mediaecho.postservice.application.command.PostCommitCommand;
import io.github.elsive2.mediaecho.postservice.infrastructure.persistence.cassandra.entity.Post;
import org.jetbrains.annotations.NotNull;

public interface PostCommitUseCase {
    @NotNull
    Post commit(@NotNull final PostCommitCommand command);
}
