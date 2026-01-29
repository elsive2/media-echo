package io.github.elsive2.postservice.exception;

import lombok.Getter;

@Getter
public abstract class ApplicationException extends RuntimeException{
    public final String code;
    public final Boolean retryable;

    protected ApplicationException(String code, String message, boolean retryable) {
        super(message);
        this.code = code;
        this.retryable = retryable;
    }
}
