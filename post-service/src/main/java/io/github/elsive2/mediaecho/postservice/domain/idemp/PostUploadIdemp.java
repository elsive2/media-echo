package io.github.elsive2.mediaecho.postservice.domain.idemp;

import lombok.Builder;
import org.jetbrains.annotations.NotNull;

import java.util.List;

@Builder
public record PostUploadIdemp(
        @NotNull PostUploadIdempId id,
        @NotNull List<PostUploadIdempMedia> postUploadIdempMedia
        ) {
}

