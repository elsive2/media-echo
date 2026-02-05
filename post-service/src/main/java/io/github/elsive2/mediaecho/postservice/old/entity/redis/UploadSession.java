package io.github.elsive2.mediaecho.postservice.old.entity.redis;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;

import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
@RedisHash(value = "UploadSession", timeToLive = 900)
public class UploadSession {
    @Id
    private @NotNull Long postId;
    private @NotNull List<Media> media;

    @Builder
    public record Media(
        @NotNull UUID mediaId,
        @NotNull String uploadId
    ) { }
}
