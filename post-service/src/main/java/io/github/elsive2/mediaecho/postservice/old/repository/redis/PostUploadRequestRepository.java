package io.github.elsive2.mediaecho.postservice.old.repository.redis;

import io.github.elsive2.mediaecho.postservice.old.entity.redis.PostUploadRequest;
import org.springframework.data.repository.CrudRepository;

import java.util.UUID;

public interface PostUploadRequestRepository extends CrudRepository<PostUploadRequest, UUID> {
}
