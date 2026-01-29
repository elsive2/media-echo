package io.github.elsive2.mediaecho.sharedcontext.exception;

public class ConflictException extends ApplicationException {
    public ConflictException(String code, String message) {
        super(code, message, false);
    }
}
