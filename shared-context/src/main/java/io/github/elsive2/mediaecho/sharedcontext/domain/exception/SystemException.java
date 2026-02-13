package io.github.elsive2.mediaecho.sharedcontext.domain.exception;

import java.util.Map;

public class SystemException extends DomainException {
    public SystemException(String message) {
        super("SOMETHING_WENT_WRONG", message, true, Map.of());
    }

    public SystemException(String code, String message, Map<String, Object> details) {
        super(code, message, true, details);
    }
}
