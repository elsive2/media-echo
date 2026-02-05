package io.github.elsive2.mediaecho.postservice.infrastructure.persistence.redis.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;

import java.util.List;
import java.util.UUID;

@Builder
@Data
@AllArgsConstructor
@RedisHash(value = "UploadSession", timeToLive = 600)
public class UploadSessionEntity {
    @Id
    private @NotNull UploadSessionEntityId id;
    private @NotNull List<UploadSessionEntityMedia> uploadSessionEntityMedia;
    private @NotNull Long postId;

    public record UploadSessionEntityMedia(
            @NotNull UUID id,
            @NotNull String uploadId,
            @NotNull Long size
    ) { }

    /**
     * idemp:{clientRequestId}:{userId}
     */
    public record UploadSessionEntityId(
            @NotNull UUID userId,
            @NotNull UUID clientRequestId
    ) { }
}
