package io.github.elsive2.postservice.repository;

import io.github.elsive2.postservice.entity.Post;
import org.springframework.data.repository.Repository;

public interface PostRepository extends Repository<Long, Post> {
}
