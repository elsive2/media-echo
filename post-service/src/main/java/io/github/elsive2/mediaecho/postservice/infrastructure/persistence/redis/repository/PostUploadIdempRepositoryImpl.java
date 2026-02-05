package io.github.elsive2.mediaecho.postservice.infrastructure.persistence.redis.repository;

import io.github.elsive2.mediaecho.postservice.application.ports.PostUploadIdempRepository;
import io.github.elsive2.mediaecho.postservice.domain.idemp.PostUploadIdempMedia;
import io.github.elsive2.mediaecho.postservice.domain.idemp.PostUploadIdempMediaId;
import io.github.elsive2.mediaecho.postservice.domain.idemp.PostUploadIdemp;
import io.github.elsive2.mediaecho.postservice.domain.idemp.PostUploadIdempId;
import io.github.elsive2.mediaecho.postservice.infrastructure.persistence.redis.entity.PostUploadIdempEntity;
import io.github.elsive2.mediaecho.postservice.infrastructure.persistence.redis.entity.PostUploadIdempEntity.PostUploadIdempEntityId;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface PostUploadIdempRepositoryImpl extends
        CrudRepository<PostUploadIdempEntity, PostUploadIdempEntityId>,
        PostUploadIdempRepository
{
    @Override
    default Optional<PostUploadIdemp> findById(@NotNull PostUploadIdempId id) {
        PostUploadIdempEntityId entityId = new PostUploadIdempEntityId(id.clientRequestId(), id.userId());

        return findById(entityId).map(this::mapEntityToAggregate);
    }

    private PostUploadIdemp mapEntityToAggregate(PostUploadIdempEntity entity) {
        return PostUploadIdemp.builder()
                .id(
                    new PostUploadIdempId(
                        entity.getId().userId(),
                        entity.getId().clientRequestId()
                ))
                .postUploadIdempMedia(
                        entity.getMedia().stream().map(media ->
                                new PostUploadIdempMedia(new PostUploadIdempMediaId(media.id()), media.size())
                        ).toList()
                )
                .build();
    }
}
