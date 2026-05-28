package io.github.elsive2.mediaecho.sharedcontext.infrastructure.web;

import io.github.elsive2.mediaecho.sharedcontext.domain.exception.ClientException;
import io.github.elsive2.mediaecho.sharedcontext.domain.exception.ConflictException;
import io.github.elsive2.mediaecho.sharedcontext.domain.exception.SystemException;
import io.github.elsive2.mediaecho.sharedcontext.infrastructure.web.dto.ErrorResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(ClientException.class)
    ResponseEntity<ErrorResponse> handleClient(ClientException e) {
        log.error(e.getMessage(), e);
        return ResponseEntity
                .badRequest()
                .body(ErrorResponse.of(e));
    }

    @ExceptionHandler(ConflictException.class)
    ResponseEntity<ErrorResponse> handleConflict(ConflictException e) {
        log.error(e.getMessage(), e);
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(ErrorResponse.of(e));
    }

    @ExceptionHandler(SystemException.class)
    ResponseEntity<ErrorResponse> handleSystem(SystemException e) {
        log.error(e.getMessage(), e);
        return ResponseEntity
                .status(HttpStatus.SERVICE_UNAVAILABLE)
                .body(ErrorResponse.of(e));
    }

    @ExceptionHandler(Exception.class)
    ResponseEntity<ErrorResponse> handle(final Exception e) {
        log.error(e.getMessage(), e);
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ErrorResponse.internal());
    }


}
