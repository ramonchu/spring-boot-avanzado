// Apartado 9.7.1: @ControllerAdvice y @ExceptionHandler
// Apartado 9.8.1: Bean Validation con @Valid
package com.ejemplo.catalogo;

import java.util.List;
import java.util.Map;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Order(Ordered.HIGHEST_PRECEDENCE)
public class GlobalExceptionHandler {

    @ExceptionHandler(
        RecursoNoEncontradoException.class)
    public ProblemDetail notFound(
            RecursoNoEncontradoException e) {
        ProblemDetail pd =
            ProblemDetail.forStatusAndDetail(
                HttpStatus.NOT_FOUND,
                e.getMessage());
        pd.setTitle("No encontrado");
        pd.setProperty("codigo", "R-001");
        return pd;
    }

    // --- Del libro, 9.8.1
    @ExceptionHandler(
        MethodArgumentNotValidException.class)
    public ProblemDetail validacion(
            MethodArgumentNotValidException e) {
        ProblemDetail pd =
            ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST,
                "Error de validación");
        List<Map<String, String>> errs =
            e.getFieldErrors().stream()
                .map(f -> Map.of(
                    "campo", f.getField(),
                    "error",
                    f.getDefaultMessage()))
                .toList();
        pd.setProperty("errores", errs);
        return pd;
    }
    // --- Fin
}
