package io.github.elsive2.mediaecho.postservice.domain.post;

import io.github.elsive2.mediaecho.sharedcontext.domain.aggregate.PostId;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

import java.util.UUID;

public record Media(
        @NotNull UUID id,
        @NotNull PostId postId,
        @NotNull Long size,
        @NotNull String extension
) {
    @NotNull
    public static Media of(
            @NotNull final UUID id,
            @NotNull final PostId postId,
            @NotNull final String extension
    ) {
        return new Media(
                id,
                postId,
                0L,
                extension
        );
    }

    @NonNull
    public String generateMediaPath() {
        return generateMediaPath(postId, id, extension);
    }

    @NotNull
    public static Media fromKey(@NotNull String s) {
        String[] path = s.split("/");

        String fileName = path[1];
        long postId = Long.parseLong(path[0]);

        String[] fileAndExtension = fileName.split("\\.");

        String fileWithoutExt = fileAndExtension[0];
        String extension = fileAndExtension[1];

        return of(
                UUID.fromString(fileWithoutExt),
                new PostId(postId),
                extension
        );
    }

    @NonNull
    public static String generateMediaPath(
            @NotNull final PostId postId,
            @NotNull final UUID id,
            @NotNull final String extension
    ) {
        return "%s/%s.%s".formatted(String.valueOf(postId.id()), id.toString(), extension);
    }

}
