package io.github.elsive2.mediaecho.postservice.application.result;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

public record CompleteUploadResult(
        @NotNull UUID mediaId,
        @NotNull String url,
        @NotNull String extension
) {
}
