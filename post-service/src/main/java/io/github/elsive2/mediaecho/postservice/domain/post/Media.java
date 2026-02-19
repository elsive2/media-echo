package io.github.elsive2.mediaecho.postservice.domain.post;

import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

import java.util.UUID;

public record Media(
        @NotNull UUID id,
        @NotNull PostId postId,
        @NotNull Long size
) {
    @NonNull
    public String generateMediaPath() {
        return "%s/%s".formatted(String.valueOf(postId.id()), id.toString());
    }

    @NotNull
    public static Media of(@NotNull UUID id, @NotNull PostId postId) {
        return new Media(
                id,
                postId,
                0L
        );
    }

    @NotNull
    public static Media fromKey(@NotNull String s) {
        String[] split = s.split("/");

        return of(
                UUID.fromString(split[1]),
                new PostId(Long.parseLong(split[0]))
        );
    }
}
