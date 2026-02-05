package io.github.elsive2.mediaecho.postservice.infrastructure.persistence.redis.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;

import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
@RedisHash(value = "PostUploadIdempotency", timeToLive = 300)
public class PostUploadIdempEntity {
    @Id
    private @NotNull PostUploadIdempEntityId id;
    private @NotNull List<Media> media;

    public record Media(
            @NotNull UUID id,
            @NotNull Long size
    ) { }

    /**
     * idemp:{clientRequestId}:{userId}
     */
    public record PostUploadIdempEntityId(
            @NotNull UUID clientRequestId,
            @NotNull UUID userId
    ) { }
}
