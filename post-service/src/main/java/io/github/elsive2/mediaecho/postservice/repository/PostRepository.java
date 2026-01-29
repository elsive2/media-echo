package io.github.elsive2.mediaecho.postservice.repository;

import io.github.elsive2.mediaecho.postservice.entity.cassandra.Post;
import org.springframework.data.repository.Repository;

public interface PostRepository extends Repository<Post, Long> {
}
