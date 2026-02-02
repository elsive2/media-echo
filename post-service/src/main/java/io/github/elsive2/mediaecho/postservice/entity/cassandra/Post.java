package io.github.elsive2.mediaecho.postservice.entity.cassandra;

import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.data.cassandra.core.mapping.PrimaryKey;
import org.springframework.data.cassandra.core.mapping.Table;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

// todo: how to separate packages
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
    private final List<String> images = new ArrayList<>();
    private final Long userId;
}
