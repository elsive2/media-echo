package io.github.elsive2.mediaecho.postservice.infrastructure.persistence.cassandra.entity;

import io.github.elsive2.mediaecho.postservice.domain.post.PostStatus;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.data.cassandra.core.mapping.PrimaryKey;
import org.springframework.data.cassandra.core.mapping.Table;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Getter
@Builder
@RequiredArgsConstructor
@Table("post")
public class PostEntity {
    @PrimaryKey
    private final Long id;
    private final String title;
    private final String description;
    @Builder.Default
    private final Set<UUID> tags = new HashSet<>();
    @Builder.Default
    private final Set<String> images = new HashSet<>();
    private final UUID userId;
    private final PostStatus status;
    private final Instant createdAt;
    private final Boolean createdEventPublished;
}
