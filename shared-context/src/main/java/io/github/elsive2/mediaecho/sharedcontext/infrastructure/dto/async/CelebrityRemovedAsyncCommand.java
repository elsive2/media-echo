package io.github.elsive2.mediaecho.sharedcontext.infrastructure.dto.async;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

@Data
@EqualsAndHashCode(callSuper = true)
@RequiredArgsConstructor
public final class CelebrityRemovedAsyncCommand extends AsyncCommand {
    private final @NotNull UUID userId;
}
