package io.github.elsive2.mediaecho.postservice.old.repository.cassandra;

import io.github.elsive2.mediaecho.postservice.old.entity.cassandra.Post;
import org.springframework.data.cassandra.repository.CassandraRepository;

public interface PostRepository extends CassandraRepository<Post, Long> {

}
