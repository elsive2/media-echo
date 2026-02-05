package io.github.elsive2.mediaecho.postservice.application.result;

import lombok.Builder;

import java.util.List;
import java.util.UUID;

@Builder
public record PostInitResult(
        long id,
        List<MediaResult> media
) {
    @Builder
    public record MediaResult(
            UUID mediaId,
            List<PartResult> parts
    ) { }

    public record PartResult(
            String uploadUrl,
            int part
    ) { }
}

