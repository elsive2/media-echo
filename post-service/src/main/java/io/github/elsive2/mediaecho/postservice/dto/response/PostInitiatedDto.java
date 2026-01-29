package io.github.elsive2.mediaecho.postservice.dto.response;

import io.github.elsive2.mediaecho.postservice.dto.PartDto;
import lombok.Builder;

import java.util.List;
import java.util.UUID;

public record PostInitiatedDto(
    long id,
    List<MediaResponseDto> media
) {
    @Builder
    public record MediaResponseDto(
        UUID mediaId,
        List<PartDto> parts
    ) { }
}
