package io.github.elsive2.mediaecho.postservice.infrastructure.persistence.redis.entity;

import io.github.elsive2.mediaecho.postservice.infrastructure.enums.UploadSessionState;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Setter;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;

import java.util.List;
import java.util.UUID;

@Builder
@Data
@AllArgsConstructor
@RedisHash(value = "UploadSession", timeToLive = 600)
public class UploadSession {
    @Id
    private @NotNull UploadSessionId id;
    private @NotNull List<UploadSessionMedia> media;
    private @NotNull UploadSessionState state;

    public record UploadSessionMedia(
            @NotNull UUID id,
            @NotNull String uploadId
    ) { }

    public record UploadSessionId(
            @NotNull Long postId,
            @NotNull UUID userId
    ) { }
}
