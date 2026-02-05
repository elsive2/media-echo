package io.github.elsive2.mediaecho.postservice.old.dto.response;

import lombok.Builder;
import org.jetbrains.annotations.NotNull;

import java.util.List;

@Builder
public record PostDto(
    @NotNull Long id,
    @NotNull String title,
    @NotNull List<MediaDto> media,
    @NotNull List<TagDto> tags
) {
    public record MediaDto(
        @NotNull String url
    ) {  }

    public record TagDto(
        @NotNull String name
    ) { }
}
