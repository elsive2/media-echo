package io.github.elsive2.mediaecho.sharedcontext.domain.exception;

import lombok.Getter;

import java.util.Map;

@Getter
public abstract class DomainException extends RuntimeException{
    private final String code;
    private final Boolean retryable;
    private final Map<String, Object> details;

    protected DomainException(
            String code,
            String message,
            boolean retryable,
            Map<String, Object> details
    ) {
        super(message);
        this.code = code;
        this.retryable = retryable;
        this.details = details;
    }
}
