package io.github.elsive2.mediaecho.postservice.infrastructure.persistence.redis.repository;

import io.github.elsive2.mediaecho.postservice.infrastructure.persistence.redis.entity.UploadSession;
import org.springframework.data.repository.CrudRepository;

public interface UploadSessionRepository extends CrudRepository<UploadSession, UploadSession.UploadSessionId> {
}
