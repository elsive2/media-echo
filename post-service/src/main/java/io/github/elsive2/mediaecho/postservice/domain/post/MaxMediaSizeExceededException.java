package io.github.elsive2.mediaecho.postservice.domain.post;

import io.github.elsive2.mediaecho.sharedcontext.domain.exception.ClientException;

import java.util.Map;

public class MaxMediaSizeExceededException extends ClientException {
    public MaxMediaSizeExceededException(final int size, final int maxSize) {
        super("MAX_MEDIA_SIZE_EXCEEDED", "Max media size exceeded ", Map.of(
                "size", size,
                "maxSize", maxSize
        ));
    }
}
