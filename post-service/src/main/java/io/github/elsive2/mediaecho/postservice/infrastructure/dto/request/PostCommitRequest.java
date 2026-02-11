package io.github.elsive2.mediaecho.postservice.infrastructure.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.hibernate.validator.constraints.Length;

import java.util.List;
import java.util.Set;
import java.util.UUID;

public record PostCommitRequest(
        @NotNull UUID clientRequestId,
        @NotNull @Positive Long id,
        @NotNull @Length(min = 2, max = 255) String title,
        @NotNull @Length(min = 2) String description,
        @Valid Set<@org.hibernate.validator.constraints.UUID UUID> tags,
        @NotNull @Valid List<@NotNull MediaDto> media
) {
    public record MediaDto(
            @NotNull UUID mediaId,
            @Valid List<PartDto> parts
    ) {
        public record PartDto(
                @NotNull @Positive Integer part,
                @NotNull String etag
        ) {  }
    }
}

