package io.github.elsive2.mediaecho.feedworker.application.usecases;

import io.github.elsive2.mediaecho.feedworker.application.repository.CelebrityRepository;
import io.github.elsive2.mediaecho.sharedcontext.application.result.SuccessfulResult;
import io.github.elsive2.mediaecho.sharedcontext.application.usecases.UseCase;
import io.github.elsive2.mediaecho.sharedcontext.infrastructure.dto.async.CelebrityRemovedAsyncCommand;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;

@RequiredArgsConstructor
@Slf4j
public final class CelebrityRemovedUseCase implements UseCase<SuccessfulResult, CelebrityRemovedAsyncCommand> {
    private final CelebrityRepository celebrityRepository;

    @Override
    @NotNull
    public SuccessfulResult handle(@NotNull final CelebrityRemovedAsyncCommand command) {
        log.debug("Handling Celebrity Removed Command - {}", command);
        if (celebrityRepository.has(command.getUserId())) {
            log.debug("Removing celebrity from storage - {}", command.getUserId());
            celebrityRepository.remove(command.getUserId());
        } else {
            log.debug("Celebrity does not exists - {}", command.getUserId());
        }
        return SuccessfulResult.success();
    }
}
