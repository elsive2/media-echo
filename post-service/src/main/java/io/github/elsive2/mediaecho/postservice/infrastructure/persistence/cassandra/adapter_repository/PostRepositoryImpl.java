package io.github.elsive2.mediaecho.postservice.infrastructure.persistence.cassandra.adapter_repository;

import io.github.elsive2.mediaecho.postservice.application.ports.PostRepository;
import io.github.elsive2.mediaecho.postservice.domain.post.*;
import io.github.elsive2.mediaecho.postservice.infrastructure.enums.OutboxEventType;
import io.github.elsive2.mediaecho.postservice.infrastructure.persistence.cassandra.entity.OutboxEventEntity;
import io.github.elsive2.mediaecho.postservice.infrastructure.persistence.cassandra.entity.PostEntity;
import io.github.elsive2.mediaecho.sharedcontext.domain.exception.SystemException;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.cassandra.core.CassandraTemplate;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class PostRepositoryImpl implements PostRepository {
    private final CassandraTemplate cassandraTemplate;
    private final ObjectMapper objectMapper;

    @Override
    public void save(@NotNull final Post post) {
        PostEntity postEntity = toEntity(post);

        Optional<PostCreatedEvent> eventOpt = post.pullEvent(PostCreatedEvent.class);

        if (eventOpt.isEmpty()) {
            throw new SystemException("Event of created post not found");
        }

        OutboxEventEntity outboxEventEntity = OutboxEventEntity.of(
                post.getClass(),
                OutboxEventType.POST_CREATED,
                objectMapper.writeValueAsString(post.getId())
        );

        cassandraTemplate.batchOps()
                .insert(postEntity, outboxEventEntity)
                .execute();
    }

    @NotNull
    private PostEntity toEntity(@NotNull final Post aggregate) {
        return PostEntity.builder()
                .id(aggregate.getId().id())
                .title(aggregate.getTitle())
                .description(aggregate.getDescription())
                .images(aggregate.getImages().stream().map(Media::id).collect(Collectors.toSet()))
                .tags(aggregate.getTags().stream().map(TagId::id).collect(Collectors.toSet()))
                .userId(aggregate.getUserId().id())
                .status(aggregate.getStatus())
                .build();
    }

    @NotNull
    private Post toAggregate(@NotNull final PostEntity entity) {
        PostId postId = new PostId(entity.getId());
        Set<Media> media = entity.getImages().stream().map(mediaId -> Media.of(mediaId, postId)).collect(Collectors.toSet());
        Set<TagId> tags = entity.getTags().stream().map(TagId::new).collect(Collectors.toSet());

        return new Post(
                postId,
                entity.getTitle(),
                entity.getDescription(),
                tags,
                media,
                new UserId(entity.getUserId()),
                entity.getStatus()
        );
    }
}
