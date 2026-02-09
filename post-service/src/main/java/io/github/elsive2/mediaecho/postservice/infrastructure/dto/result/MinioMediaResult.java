package io.github.elsive2.mediaecho.postservice.infrastructure.dto.result;

import io.github.elsive2.mediaecho.postservice.application.result.MediaResult;
import lombok.Builder;

import java.util.List;
import java.util.UUID;

@Builder
public record MinioMediaResult(
        UUID mediaId,
        List<PartResult> parts
) implements MediaResult {
    public record PartResult(
            String uploadUrl,
            int part
    ) { }
}