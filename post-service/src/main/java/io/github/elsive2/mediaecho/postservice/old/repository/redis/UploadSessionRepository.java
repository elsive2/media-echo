package io.github.elsive2.mediaecho.postservice.old.repository.redis;

import io.github.elsive2.mediaecho.postservice.old.entity.redis.UploadSession;
import org.springframework.data.repository.CrudRepository;

public interface UploadSessionRepository extends CrudRepository<UploadSession, String> {
}
