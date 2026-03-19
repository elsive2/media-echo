package io.github.elsive2.mediaecho.feedworker.application.usecases;

import io.github.elsive2.mediaecho.feedworker.application.command.CelebrityAddedCommand;
import io.github.elsive2.mediaecho.feedworker.application.repository.CelebrityRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;

@Slf4j
@RequiredArgsConstructor
public class CelebrityAddedUseCaseImpl implements CelebrityAddedUseCase {
    private final CelebrityRepository celebrityRepository;

    @Override
    public void handle(@NotNull CelebrityAddedCommand command) {
        log.debug("Handling Celebrity Added Command - {}", command);
        if (!celebrityRepository.has(command.userId())) {
            log.debug("Adding celebrity to storage - {}", command.userId());
            celebrityRepository.add(command.userId());
        } else {
            log.debug("Celebrity already exists - {}", command.userId());
        }
    }
}
