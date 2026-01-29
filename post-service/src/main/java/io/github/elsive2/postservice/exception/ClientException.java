package io.github.elsive2.postservice.exception;

public class ClientException extends ApplicationException {
    public ClientException(String code, String message) {
        super(code, message, false);
    }
}
