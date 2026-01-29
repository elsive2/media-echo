package io.github.elsive2.mediaecho.postservice.repository.redis;

import io.github.elsive2.mediaecho.postservice.entity.redis.PostUploadRequest;
import org.springframework.data.repository.CrudRepository;

import java.util.UUID;

public interface PostUploadRequestRepository extends CrudRepository<PostUploadRequest, UUID> {
}
