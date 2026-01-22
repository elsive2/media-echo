package io.github.elsive2.postservice.entity;

import lombok.RequiredArgsConstructor;
import org.springframework.data.cassandra.core.mapping.PrimaryKey;
import org.springframework.data.cassandra.core.mapping.Table;

import java.util.Collection;

@RequiredArgsConstructor
@Table
public class Post {
    @PrimaryKey
    private final Long id;
    private final String title;
    private final String description;
    private final Collection<String> tags;
    private final Collection<String> images;
    private final Long userId;
}
