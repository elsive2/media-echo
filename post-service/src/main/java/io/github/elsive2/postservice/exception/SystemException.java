package io.github.elsive2.postservice.exception;

public class SystemException extends ApplicationException {
    public SystemException(String code, String message) {
        super(code, message, true);
    }
}
