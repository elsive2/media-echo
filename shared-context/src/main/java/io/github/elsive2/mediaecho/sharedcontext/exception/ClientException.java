package io.github.elsive2.mediaecho.sharedcontext.exception;

import java.util.Map;

public class ClientException extends DomainException {
    public ClientException(String code, String message, Map<String, Object> details) {
        super(code, message, false, details);
    }
}
