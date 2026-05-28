package io.github.elsive2.mediaecho.sharedcontext.infrastructure.web.dto;


import io.github.elsive2.mediaecho.sharedcontext.domain.exception.DomainException;
import org.slf4j.MDC;

import java.util.Map;

public record ErrorResponse(
    String code,
    String message,
    boolean retryable,
    String traceId,
    Map<String, Object> details
) {
    public static ErrorResponse of(DomainException e) {
        return new ErrorResponse(
                e.getCode(),
                e.getMessage(),
                e.getRetryable(),
                MDC.get("traceId"),
                e.getDetails()
        );
    }

    public static ErrorResponse internal() {
        return new ErrorResponse(
                "INTERNAL_ERROR",
                "Unexpected error",
                false,
                MDC.get("traceId"),
                Map.of()
        );
    }
}
