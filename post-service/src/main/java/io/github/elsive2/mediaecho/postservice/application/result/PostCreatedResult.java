package io.github.elsive2.mediaecho.postservice.application.result;

import lombok.Builder;
import org.jetbrains.annotations.NotNull;

import java.util.Set;

@Builder
public record PostCreatedResult(
        @NotNull Long id,
        @NotNull String title,
        @NotNull String description,
        @NotNull Set<String> imageUrls,
        @NotNull Set<String> tags
) { }
