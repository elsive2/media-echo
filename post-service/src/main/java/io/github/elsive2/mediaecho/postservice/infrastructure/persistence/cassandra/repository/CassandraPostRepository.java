package io.github.elsive2.mediaecho.postservice.infrastructure.persistence.cassandra.repository;

import io.github.elsive2.mediaecho.postservice.domain.post.Post;
import io.github.elsive2.mediaecho.postservice.domain.post.PostId;
import io.github.elsive2.mediaecho.postservice.infrastructure.persistence.cassandra.entity.PostEntity;
import org.springframework.data.cassandra.repository.CassandraRepository;

public interface CassandraPostRepository extends CassandraRepository<PostEntity, Long> {
}
