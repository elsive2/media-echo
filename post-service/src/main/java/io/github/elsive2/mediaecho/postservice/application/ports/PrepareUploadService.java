package io.github.elsive2.mediaecho.postservice.application.ports;

import io.github.elsive2.mediaecho.postservice.application.result.MediaResult;
import io.github.elsive2.mediaecho.postservice.domain.post.MediaId;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.UUID;

public interface PrepareUploadService {
    @NotNull
    List<? extends MediaResult> prepareUpload(
            @NotNull List<MediaId> mediaIds,
            @NotNull Long postId,
            @NotNull UUID userId
    );
}
