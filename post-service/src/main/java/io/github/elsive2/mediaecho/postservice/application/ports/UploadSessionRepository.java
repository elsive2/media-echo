package io.github.elsive2.mediaecho.postservice.application.ports;

import io.github.elsive2.mediaecho.postservice.domain.upload.UploadSession;
import io.github.elsive2.mediaecho.postservice.domain.upload.UploadSessionId;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

public interface UploadSessionRepository {
    void save(@NotNull UploadSession uploadSession);

    Optional<UploadSession> findById(@NotNull UploadSessionId id);
}
