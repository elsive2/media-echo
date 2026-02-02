package io.github.elsive2.mediaecho.postservice.dto.request;

import java.util.List;
import java.util.Set;

// todo: validation
public record PostCommitDto(
    Long id,
    String title,
    String description,
    Set<String> tags,
    List<MediaDto> media
) {
    public record MediaDto(
        String mediaId,
        List<PartDto> parts
    ) {
        public record PartDto(
                Integer part,
                String etag
        ) { }
    }
}
