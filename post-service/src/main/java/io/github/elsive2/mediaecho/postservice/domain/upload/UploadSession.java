package io.github.elsive2.mediaecho.postservice.domain.upload;

import lombok.Builder;
import org.jetbrains.annotations.NotNull;

import java.util.List;

@Builder
public record UploadSession(
        @NotNull UploadSessionId id,
        @NotNull List<UploadSessionMedia> media,
        @NotNull UploadSessionPostId postId
) {  }
