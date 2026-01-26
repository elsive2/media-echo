package io.github.elsive2.postservice.dto.request;

import java.util.List;

public record PostInitDto(
    List<MediaDto> media
) {
    public record MediaDto(
        String type,
        long size
    ) {  }
}