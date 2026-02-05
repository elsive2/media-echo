package io.github.elsive2.mediaecho.postservice.application.ports;

import io.github.elsive2.mediaecho.postservice.domain.idemp.PostUploadIdemp;
import io.github.elsive2.mediaecho.postservice.domain.idemp.PostUploadIdempId;

import java.util.Optional;

public interface PostUploadIdempRepository {
    Optional<PostUploadIdemp> findById(PostUploadIdempId id);
}
