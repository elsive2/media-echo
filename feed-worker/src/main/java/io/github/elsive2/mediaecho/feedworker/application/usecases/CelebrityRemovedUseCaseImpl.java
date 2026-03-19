package io.github.elsive2.mediaecho.feedworker.application.usecases;

import io.github.elsive2.mediaecho.feedworker.application.command.CelebrityRemovedCommand;
import io.github.elsive2.mediaecho.feedworker.application.repository.CelebrityRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;

@RequiredArgsConstructor
@Slf4j
public class CelebrityRemovedUseCaseImpl implements CelebrityRemovedUseCase {
    private final CelebrityRepository celebrityRepository;

    public void handle(@NotNull final CelebrityRemovedCommand command) {
        log.debug("Handling Celebrity Removed Command - {}", command);
        if (celebrityRepository.has(command.userId())) {
            log.debug("Removing celebrity from storage - {}", command.userId());
            celebrityRepository.remove(command.userId());
        } else {
            log.debug("Celebrity does not exists - {}", command.userId());
        }
    }
}
