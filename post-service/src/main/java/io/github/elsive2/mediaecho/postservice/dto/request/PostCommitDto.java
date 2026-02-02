package io.github.elsive2.mediaecho.postservice.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.hibernate.validator.constraints.Length;

import java.util.List;
import java.util.Set;

public record PostCommitDto(
        @NotNull @Positive Long id,
        @NotNull @Length(min = 2, max = 255) String title,
        @NotNull @Length(min = 2) String description,
        @Valid Set<@Length(min = 2, max = 255) String> tags,
        @Valid List<MediaDto> media
) {
    public record MediaDto(
            @NotNull String mediaId,
            @Valid List<PartDto> parts
    ) {
        public record PartDto(
                @NotNull @Positive Integer part,
                @NotNull String etag
        ) {  }
    }
}

