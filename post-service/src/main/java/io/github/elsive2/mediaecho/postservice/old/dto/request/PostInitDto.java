package io.github.elsive2.mediaecho.postservice.old.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import java.util.List;
import java.util.UUID;

public record PostInitDto(
    @Valid List<MediaDto> media,
    @NotNull UUID clientRequestId
) {
    // todo: Handle when empty
    public record MediaDto(
        @NotNull String type,
        long size
    ) {  }
}