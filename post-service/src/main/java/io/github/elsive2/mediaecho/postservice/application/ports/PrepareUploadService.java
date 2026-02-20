package io.github.elsive2.mediaecho.postservice.application.ports;

import io.github.elsive2.mediaecho.postservice.application.command.PostCommitCommand;
import io.github.elsive2.mediaecho.postservice.application.result.CompleteUploadResult;
import io.github.elsive2.mediaecho.postservice.application.result.MediaResult;
import io.github.elsive2.mediaecho.postservice.domain.post.Media;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

import java.util.List;
import java.util.Set;
import java.util.UUID;

public interface PrepareUploadService {
    @NotNull
    List<? extends MediaResult> prepareUpload(
            @NotNull List<Media> media,
            @NotNull Long postId,
            @NotNull UUID userId
    );

    @NonNull Set<CompleteUploadResult> completeUpload(
            @NotNull Long postId,
            @NotNull UUID userId,
            @NotNull List<PostCommitCommand.MediaDto> media
    );

    void compensateUpload(
            @NonNull Long postId,
            @NonNull UUID userId
    );
}
