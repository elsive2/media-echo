package io.github.elsive2.mediaecho.postservice.domain.upload;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

public record UploadSessionId(
        @NotNull UUID clientRequestId,
        @NotNull UUID userId
) { }
