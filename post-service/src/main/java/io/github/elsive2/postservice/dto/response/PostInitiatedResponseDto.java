package io.github.elsive2.postservice.dto.response;

import java.util.List;
import java.util.UUID;

public record PostInitiatedResponseDto(
    long id,
    List<MediaResponseDto> media
) {
    public record MediaResponseDto(
        UUID mediaId,
        String uploadId,
        List<PartDto> parts
    ) {
        public record PartDto(
            String uploadUrl,
            int part
        ) { }
    }
}
