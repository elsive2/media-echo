package io.github.elsive2.postservice.dto.request;

import java.util.List;

public record PostCommitDto(
    List<MediaDto> media
) {
    public record MediaDto(
        String uploadUrl,
        List<PartDto> parts
    ) {
        public record PartDto(
                int part,
                String etag
        ) { }
    }
}
