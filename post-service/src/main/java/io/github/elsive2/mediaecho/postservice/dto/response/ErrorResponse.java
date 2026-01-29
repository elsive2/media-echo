package io.github.elsive2.mediaecho.postservice.dto.response;


import io.github.elsive2.mediaecho.postservice.exception.ApplicationException;
import org.slf4j.MDC;

public record ErrorResponse(
    String code,
    String message,
    boolean retryable,
    String traceId
) {
    public static ErrorResponse of(ApplicationException e) {
        return new ErrorResponse(
                e.getCode(),
                e.getMessage(),
                e.getRetryable(),
                MDC.get("traceId")
        );
    }

    public static ErrorResponse internal() {
        return new ErrorResponse(
                "INTERNAL_ERROR",
                "Unexpected error",
                false,
                MDC.get("traceId")
        );
    }
}
