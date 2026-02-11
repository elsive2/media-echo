package io.github.elsive2.mediaecho.postservice.infrastructure.exception;

import io.github.elsive2.mediaecho.postservice.infrastructure.persistence.redis.entity.UploadSession;
import io.github.elsive2.mediaecho.sharedcontext.domain.exception.ClientException;
import org.jetbrains.annotations.NotNull;

import java.util.Map;

public final class UploadSessionNotFoundException extends ClientException {
    public UploadSessionNotFoundException(@NotNull UploadSession.UploadSessionId id) {
        super("UPLOAD_SESSION_NOT_FOUND", "Upload session not found", Map.of(
                "user_id", id.userId(),
                "post_id", id.postId()
        ));
    }
}
