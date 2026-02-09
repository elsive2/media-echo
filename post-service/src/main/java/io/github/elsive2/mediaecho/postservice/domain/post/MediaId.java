package io.github.elsive2.mediaecho.postservice.domain.post;

import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

import java.util.UUID;

public record MediaId(
        @NotNull UUID id,
        @NotNull PostId postId,
        @NotNull Long size
) {
    @NonNull
    public String generateMediaPath() {
        return "%s/%s".formatted(String.valueOf(postId.id()), id.toString());
    }
}
