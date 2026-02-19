package io.github.elsive2.mediaecho.postservice.infrastructure.result;

import io.github.elsive2.mediaecho.postservice.application.result.PostInitResult;
import io.github.elsive2.mediaecho.postservice.infrastructure.dto.result.MinioMediaResult;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public record CachedPostInitResult(
        long id,
        @NotNull List<MinioMediaResult> media
) {
    @NotNull
    public static CachedPostInitResult ofRes(@NotNull final PostInitResult res) {
        List<MinioMediaResult> media = res.media()
                .stream()
                .filter(MinioMediaResult.class::isInstance)
                .map(MinioMediaResult.class::cast)
                .toList();

        return new CachedPostInitResult(res.id(), media);
    }
}
