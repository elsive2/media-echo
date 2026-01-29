package io.github.elsive2.mediaecho.postservice.exception;

import io.github.elsive2.mediaecho.postservice.dto.response.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ClientException.class)
    ResponseEntity<ErrorResponse> handleClient(ClientException e) {
        return ResponseEntity
                .badRequest()
                .body(ErrorResponse.of(e));
    }

    @ExceptionHandler(ConflictException.class)
    ResponseEntity<ErrorResponse> handleConflict(ConflictException e) {
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(ErrorResponse.of(e));
    }

    @ExceptionHandler(SystemException.class)
    ResponseEntity<ErrorResponse> handleSystem(SystemException e) {
        return ResponseEntity
                .status(HttpStatus.SERVICE_UNAVAILABLE)
                .body(ErrorResponse.of(e));
    }

    @ExceptionHandler(Exception.class)
    ResponseEntity<ErrorResponse> handle(final Exception e) {
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ErrorResponse.internal());
    }


}
