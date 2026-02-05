package io.github.elsive2.mediaecho.postservice.domain.upload;

import org.jetbrains.annotations.NotNull;

public record UploadSessionMedia(
        @NotNull UploadSessionMediaId mediaId,
        @NotNull UploadSessionUploadId uploadId,
        @NotNull Long size
) { }
