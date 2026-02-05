package io.github.elsive2.mediaecho.postservice.infrastructure.dto.request;

import io.github.elsive2.mediaecho.postservice.old.dto.request.PostInitDto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import java.util.List;
import java.util.UUID;

public record PostInitRequest(
        @Valid List<PostInitDto.MediaDto> media,
        @NotNull UUID clientRequestId
) {
    public record MediaDto(
            @NotNull String type,
            long size
    ) {  }
}
