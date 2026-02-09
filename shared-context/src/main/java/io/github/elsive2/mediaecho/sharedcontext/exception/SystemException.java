package io.github.elsive2.mediaecho.sharedcontext.exception;

import java.util.Map;

public class SystemException extends DomainException {
    public SystemException(String code, String message, Map<String, Object> details) {
        super(code, message, true, details);
    }
}
