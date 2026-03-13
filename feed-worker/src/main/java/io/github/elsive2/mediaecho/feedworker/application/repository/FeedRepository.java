package io.github.elsive2.mediaecho.feedworker.application.repository;

import io.github.elsive2.mediaecho.feedworker.domain.feed.Feed;

import java.util.List;

public interface FeedRepository {
    void batchSave(List<Feed> feeds);
}
