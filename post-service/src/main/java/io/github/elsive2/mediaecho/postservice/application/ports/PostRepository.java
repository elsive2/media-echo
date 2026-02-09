package io.github.elsive2.mediaecho.postservice.application.ports;

import io.github.elsive2.mediaecho.postservice.domain.post.Post;

public interface PostRepository {
    void save(Post post);
}
