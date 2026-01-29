package io.github.elsive2.mediaecho.postservice.dto.response;

import lombok.Builder;

import java.util.List;

@Builder
public record PostCreatedDto(
    String id,
    String title,
    List<MediaDto> media
) {
    public record MediaDto(
        String url,
        String uploadId
    ) {  }
}
