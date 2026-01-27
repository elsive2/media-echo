package io.github.elsive2.postservice.entity.redis;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;

import java.io.Serializable;
import java.util.List;

import java.util.UUID;

@Data
@AllArgsConstructor
@RedisHash("UploadSession")
public class UploadSession implements Serializable {
    @Id
    private Long postId;
    private List<Media> media;

    @Builder
    public record Media(
        UUID mediaId,
        String uploadId
    ) { }
}
