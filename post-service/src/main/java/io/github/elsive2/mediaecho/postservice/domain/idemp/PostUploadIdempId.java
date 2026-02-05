package io.github.elsive2.mediaecho.postservice.domain.idemp;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

public record PostUploadIdempId(
        @NotNull UUID userId,
        @NotNull UUID clientRequestId
    ) {
}
