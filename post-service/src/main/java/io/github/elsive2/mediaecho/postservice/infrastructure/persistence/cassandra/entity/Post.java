package io.github.elsive2.mediaecho.postservice.infrastructure.persistence.cassandra.entity;

import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.data.cassandra.core.mapping.PrimaryKey;
import org.springframework.data.cassandra.core.mapping.Table;

import java.util.*;

@Getter
@Builder
@RequiredArgsConstructor
@Table
public class Post {
    @PrimaryKey
    private final Long id;
    private final String title;
    private final String description;
    @Builder.Default
    private final Set<String> tags = new HashSet<>();
    @Builder.Default
    private final List<UUID> images = new ArrayList<>();
    private final Long userId;
}
