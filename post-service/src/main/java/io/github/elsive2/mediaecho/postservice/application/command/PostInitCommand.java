package io.github.elsive2.mediaecho.postservice.application.command;

import io.github.elsive2.mediaecho.postservice.old.dto.request.PostInitDto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.util.List;
import java.util.UUID;

@Builder
public record PostInitCommand(
        @Valid List<PostInitCommand.MediaDto> media,
        @NotNull UUID clientRequestId,
        @NotNull UUID userId
) {
    // todo: Handle when empty
    public record MediaDto(
            String type,
            long size
    ) {  }
}
