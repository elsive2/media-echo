package io.github.elsive2.mediaecho.feedservice.application.usecases;

import io.github.elsive2.mediaecho.feedservice.application.query.FeedQuery;
import io.github.elsive2.mediaecho.feedservice.application.repository.FeedRepository;
import io.github.elsive2.mediaecho.feedservice.domain.feed.Feed;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.List;

@RequiredArgsConstructor
public class FeedQueryUseCaseImpl implements FeedQueryUseCase {
    private final FeedRepository feedRepository;

    @Override
    public void handle(@NotNull FeedQuery query) {
        List<Feed> feed = feedRepository.getByUserId(query.userId(), query.cursor(), query.limit());


    }
}
