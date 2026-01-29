package io.github.elsive2.mediaecho.postservice.dto.request;

import java.util.List;
import java.util.UUID;

public record PostInitDto(
    List<MediaDto> media,
    UUID clientRequestId
) {
    public record MediaDto(
        String type,
        long size
    ) {  }
}