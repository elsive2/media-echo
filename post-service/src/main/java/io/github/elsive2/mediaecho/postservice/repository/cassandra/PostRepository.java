package io.github.elsive2.mediaecho.postservice.repository.cassandra;

import io.github.elsive2.mediaecho.postservice.entity.cassandra.Post;
import org.springframework.data.cassandra.repository.CassandraRepository;
import org.springframework.data.repository.CrudRepository;

public interface PostRepository extends CassandraRepository<Post, Long> {

}
