package io.github.elsive2.mediaecho.postservice.application.result;

import java.util.List;
import java.util.UUID;

public record PreSignMultipartUploadResult (
        String uploadUrl,
        List<PartDto> parts,
        UUID mediaId
) {
    public record PartDto(
            String uploadUrl,
            int part
    ) { }
}
