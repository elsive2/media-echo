package io.github.elsive2.postservice.repository.redis;

import io.github.elsive2.postservice.entity.redis.UploadSession;
import org.springframework.data.repository.CrudRepository;

public interface UploadSessionRepository extends CrudRepository<UploadSession, String> {
}
