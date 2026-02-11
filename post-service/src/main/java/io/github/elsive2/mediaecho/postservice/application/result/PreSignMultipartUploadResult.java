package io.github.elsive2.mediaecho.postservice.application.result;

import org.jetbrains.annotations.NotNull;

import java.util.List;

public record PreSignMultipartUploadResult (
        @NotNull String uploadId,
        @NotNull List<PartDto> parts,
        @NotNull String mediaId
) {
    public record PartDto(
            @NotNull String uploadUrl,
            @NotNull Integer part
    ) { }
}
