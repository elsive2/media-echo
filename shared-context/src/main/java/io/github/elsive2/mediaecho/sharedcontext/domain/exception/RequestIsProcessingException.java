package io.github.elsive2.mediaecho.sharedcontext.domain.exception;

import java.util.Map;

public final class RequestIsProcessingException extends SystemException {
    public RequestIsProcessingException() {
        super("REQUEST_IS_PROCESSING", "The request is processing now. Try again later", Map.of());
    }
}
