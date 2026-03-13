package io.github.elsive2.mediaecho.feedworker.application.repository;

import java.util.UUID;

public interface CelebrityRepository {
    boolean has(UUID authorId);

    void add(UUID authorId);

    void remove(UUID authorId);
}
