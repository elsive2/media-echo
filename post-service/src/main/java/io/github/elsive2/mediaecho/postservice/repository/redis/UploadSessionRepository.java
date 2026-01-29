package io.github.elsive2.mediaecho.postservice.repository.redis;

import io.github.elsive2.mediaecho.postservice.entity.redis.UploadSession;
import org.springframework.data.repository.CrudRepository;

public interface UploadSessionRepository extends CrudRepository<UploadSession, String> {
}
