package io.github.elsive2.mediaecho.postservice.infrastructure.persistence.redis.entity;

import io.github.elsive2.mediaecho.postservice.infrastructure.enums.UploadSessionState;
import lombok.*;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Builder(access = AccessLevel.PRIVATE)
@Getter
@ToString
@EqualsAndHashCode
@RedisHash(value = "UploadSession", timeToLive = 600)
public class UploadSession {
    @Id
    private @NotNull String id;
    @Setter
    private @NotNull List<UploadSessionMedia> media;
    @Setter
    private @NotNull UploadSessionState state;

    public record UploadSessionMedia(
            @NotNull UUID id,
            @NotNull String uploadId,
            @NotNull String extension
    ) { }

    public record UploadSessionId(
            @NotNull Long postId,
            @NotNull UUID userId
    ) {
        public String generateKey() {
            return "upload_session:%d:%s".formatted(postId, userId);
        }
    }

    @NotNull
    public static UploadSession of(
            @NotNull final UploadSessionId id
    ) {
        return of(id.postId, id.userId);
    }

    @NotNull
    public static UploadSession of(
            @NotNull final Long postId,
            @NotNull final UUID userId
    ) {
        UploadSessionId id = new UploadSessionId(postId, userId);

        return new UploadSession(
                id.generateKey(),
                new ArrayList<>(),
                UploadSessionState.CREATED
        );
    }
}
