package io.github.elsive2.mediaecho.postservice.infrastructure.persistence.redis.repository;

import io.github.elsive2.mediaecho.postservice.application.ports.UploadSessionRepository;
import io.github.elsive2.mediaecho.postservice.domain.upload.*;
import io.github.elsive2.mediaecho.postservice.infrastructure.persistence.redis.entity.UploadSessionEntity;
import io.github.elsive2.mediaecho.postservice.infrastructure.persistence.redis.entity.UploadSessionEntity.UploadSessionEntityId;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface UploadSessionRepositoryImpl extends
        CrudRepository<UploadSessionEntity, UploadSessionEntityId>,
        UploadSessionRepository
{
    @Override
    default Optional<UploadSession> findById(@NotNull UploadSessionId id) {
        UploadSessionEntityId entityId = new UploadSessionEntityId(id.clientRequestId(), id.userId());

        return findById(entityId).map(this::mapEntityToAggregate);
    }

    @Override
    default void save(@NonNull UploadSession uploadSession) {
        save(mapAggregateToEntity(uploadSession));
    }

    private UploadSession mapEntityToAggregate(UploadSessionEntity entity) {
        return UploadSession.builder()
                .id(
                        new UploadSessionId(
                                entity.getId().userId(),
                                entity.getId().clientRequestId()
                        ))
                .media(
                        entity.getUploadSessionEntityMedia().stream().map(media ->
                                new UploadSessionMedia(
                                        new UploadSessionMediaId(media.id()),
                                        new UploadSessionUploadId(media.uploadId()),
                                        media.size()
                                )
                        ).toList()
                )
                .postId(new UploadSessionPostId(entity.getPostId()))
                .build();
    }

    private UploadSessionEntity mapAggregateToEntity(UploadSession aggregate) {
        return UploadSessionEntity.builder()
                .id(
                        new UploadSessionEntityId(
                                aggregate.id().userId(),
                                aggregate.id().clientRequestId()
                        ))
                .uploadSessionEntityMedia(
                        aggregate.media().stream().map(media ->
                                new UploadSessionEntity.UploadSessionEntityMedia(
                                        media.mediaId().id(),
                                        media.uploadId().id(),
                                        media.size()
                                )
                        ).toList()
                )
                .postId(aggregate.postId().id())
                .build();
    }
}
