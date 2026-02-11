package io.github.elsive2.mediaecho.postservice.infrastructure.exception;

import io.github.elsive2.mediaecho.sharedcontext.domain.exception.SystemException;

import java.util.Map;

public class IllegalUploadSessionStateException extends SystemException {
    public IllegalUploadSessionStateException() {
        super("ILLEGAL_UPLOAD_SESSION_STATE", "Upload session state is illegal", Map.of());
    }
}
