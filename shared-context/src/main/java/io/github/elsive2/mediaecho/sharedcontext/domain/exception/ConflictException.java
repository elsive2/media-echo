package io.github.elsive2.mediaecho.sharedcontext.domain.exception;

import java.util.Map;

public class ConflictException extends DomainException {
    public ConflictException(String code, String message, Map<String, Object> details) {
        super(code, message, false, details);
    }
}
