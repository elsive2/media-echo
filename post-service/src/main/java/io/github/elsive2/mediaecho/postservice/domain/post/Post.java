package io.github.elsive2.mediaecho.postservice.domain.post;

import lombok.Builder;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

import java.util.Set;
import java.util.UUID;

@Builder
public record Post(
        PostId id,
        String title,
        String description,
        Set<TagId> tags,
        Set<MediaId> images,
        UserId userId,
        Status status
) {
    // Invariants
}
