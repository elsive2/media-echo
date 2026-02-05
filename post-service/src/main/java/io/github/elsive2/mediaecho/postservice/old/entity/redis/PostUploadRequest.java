package io.github.elsive2.mediaecho.postservice.old.entity.redis;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;

import java.util.List;
import java.util.UUID;


@Data
@AllArgsConstructor
@RedisHash(value = "PostUploadRequest", timeToLive = 300)
public class PostUploadRequest {
    @Id
    private @NotNull UUID clientRequestId;
    private @NotNull Long postId;
    private @NotNull List<Media> media;

    public record Media(
            @NotNull UUID id,
            @NotNull Long size
    ) { }
}
