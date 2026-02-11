package io.github.elsive2.mediaecho.postservice.infrastructure.exception;

import io.github.elsive2.mediaecho.sharedcontext.domain.exception.SystemException;

import java.util.Map;

public class RequestIsProcessingException extends SystemException {
    public RequestIsProcessingException() {
        super("REQUEST_IS_PROCESSING", "The request is processing now. Try again later", Map.of());
    }
}
