package io.github.elsive2.mediaecho.postservice.infrastructure.persistence.cassandra.adapter_repository;

import io.github.elsive2.mediaecho.postservice.application.ports.PostRepository;
import io.github.elsive2.mediaecho.postservice.domain.post.*;
import io.github.elsive2.mediaecho.postservice.infrastructure.persistence.cassandra.entity.PostEntity;
import io.github.elsive2.mediaecho.postservice.infrastructure.persistence.cassandra.repository.CassandraPostRepository;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Repository;

import java.util.stream.Collectors;

@RequiredArgsConstructor
@Repository
public class PostRepositoryImpl implements PostRepository {
    private final CassandraPostRepository cassandraPostRepository;

    @Override
    public void save(@NotNull final Post post) {
        cassandraPostRepository.save(toEntity(post));
    }

    @NotNull
    private PostEntity toEntity(@NotNull final Post aggregate) {
        return PostEntity.builder()
                .id(aggregate.id().id())
                .title(aggregate.title())
                .description(aggregate.description())
                .images(aggregate.images().stream().map(Media::id).collect(Collectors.toSet()))
                .tags(aggregate.tags().stream().map(TagId::id).collect(Collectors.toSet()))
                .userId(aggregate.userId().id())
                .build();
    }

    @NotNull
    private Post toAggregate(@NotNull final PostEntity entity) {
        PostId postId = new PostId(entity.getId());

        return Post.builder()
                .id(postId)
                .title(entity.getTitle())
                .description(entity.getDescription())
                .images(entity.getImages().stream().map(mediaId -> new Media(mediaId, postId, 0L)).collect(Collectors.toSet()))
                .tags(entity.getTags().stream().map(TagId::new).collect(Collectors.toSet()))
                .userId(new UserId(entity.getUserId()))
                .build();
    }
}
