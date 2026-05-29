package io.github.elsive2.mediaecho.feedworker.application.usecases;

import io.github.elsive2.mediaecho.feedworker.application.repository.CelebrityRepository;
import io.github.elsive2.mediaecho.sharedcontext.application.result.SuccessfulResult;
import io.github.elsive2.mediaecho.sharedcontext.application.usecases.UseCase;
import io.github.elsive2.mediaecho.sharedcontext.infrastructure.dto.async.CelebrityAddedAsyncCommand;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;

@Slf4j
@RequiredArgsConstructor
public class CelebrityAddedUseCase implements UseCase<SuccessfulResult, CelebrityAddedAsyncCommand> {
    private final CelebrityRepository celebrityRepository;

    @Override
    @NotNull
    public SuccessfulResult handle(@NotNull CelebrityAddedAsyncCommand command) {
        log.debug("Handling Celebrity Added Command - {}", command);
        if (!celebrityRepository.has(command.getUserId())) {
            log.debug("Adding celebrity to storage - {}", command.getUserId());
            celebrityRepository.add(command.getUserId());
        } else {
            log.debug("Celebrity already exists - {}", command.getUserId());
        }
    }
}
