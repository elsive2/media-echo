package io.github.elsive2.mediaecho.postservice.application.dto;

import org.jetbrains.annotations.NotNull;

public record PartDto(
        @NotNull Integer partNum,
        @NotNull String partId
) {
}
