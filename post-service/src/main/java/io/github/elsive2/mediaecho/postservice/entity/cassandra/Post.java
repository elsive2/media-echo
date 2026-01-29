package io.github.elsive2.mediaecho.postservice.entity.cassandra;

import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.data.cassandra.core.mapping.PrimaryKey;
import org.springframework.data.cassandra.core.mapping.Table;

import java.util.List;
import java.util.Set;

@Getter
@Builder
@RequiredArgsConstructor
@Table
public class Post {
    @PrimaryKey
    private final Long id;
    private final String title;
    private final String description;
    private final Set<String> tags;
    private final List<String> images;
    private final Long userId;
}
