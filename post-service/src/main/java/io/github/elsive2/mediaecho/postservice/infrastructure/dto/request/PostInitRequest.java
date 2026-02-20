package io.github.elsive2.mediaecho.postservice.infrastructure.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import java.util.List;
import java.util.UUID;

public record PostInitRequest(
        @NotNull @Valid List<@NotNull MediaDto> media,
        @NotNull UUID clientRequestId
) {
    public record MediaDto(
            @NotNull String extension,
            long size
    ) {  }
}
