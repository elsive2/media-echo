package io.github.elsive2.mediaecho.postservice.domain.post;

import io.github.elsive2.mediaecho.sharedcontext.domain.exception.ClientException;

import java.util.Map;

public final class MaxTagsCountExceededException extends ClientException {
    public MaxTagsCountExceededException(final int tagCount, final int maxTagCount) {
        super("MAX_TAGS_COUNT_EXCEEDED", "Max tag count exceeded", Map.of(
                "tagCount", tagCount,
                "maxtagCount", maxTagCount
        ));
    }
}
