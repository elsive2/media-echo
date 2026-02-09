package io.github.elsive2.mediaecho.postservice.application.command;

import io.github.elsive2.mediaecho.postservice.application.dto.PartDto;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Set;
import java.util.UUID;

public record PostCommitCommand(
        @NotNull Long id,
        @NotNull String title,
        @NotNull String description,
        @NotNull Set<String> tags,
        @NotNull List<MediaDto> media,
        @NotNull UUID userId
) {
    public record MediaDto(
            @NotNull UUID mediaId,
            @NotNull List<PartDto> parts
    ) {
    }

}
