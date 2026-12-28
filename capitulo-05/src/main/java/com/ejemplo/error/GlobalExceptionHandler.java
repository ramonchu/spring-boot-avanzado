// Apartado 5.6.1: @ExceptionHandler y @ControllerAdvice
package com.ejemplo.error;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(
        EntityNotFoundException.class)
    ResponseEntity<ProblemDetail>
          noEncontrado(
            EntityNotFoundException e) {
        var pd = ProblemDetail
            .forStatusAndDetail(
                HttpStatus.NOT_FOUND,
                e.getMessage());
        return ResponseEntity
            .status(404).body(pd);
    }
    @ExceptionHandler(Exception.class)
    ResponseEntity<ProblemDetail>
          generico(Exception e) {
        var pd = ProblemDetail
            .forStatusAndDetail(HttpStatus
              .INTERNAL_SERVER_ERROR,
              "Error interno");
        return ResponseEntity
            .internalServerError()
            .body(pd);
    }

    // --- Del libro, 5.6.1
    @ExceptionHandler({
        AccessDeniedException.class,
        AuthenticationException.class})
    void seguridad(RuntimeException e) {
        throw e;
    }
    // --- Fin
}
