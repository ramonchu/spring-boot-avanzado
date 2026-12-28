// Apartado 5.3.2: Mensajes de error y respuestas de problema (RFC 9457)
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo.factura;

import java.net.URI;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.ErrorResponseException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FacturaController {

    @GetMapping("/api/facturas/{id}")
    String obtener(@PathVariable Long id) {
        // --- Del libro, 5.3.2
        var pd = ProblemDetail
            .forStatus(HttpStatus.NOT_FOUND);
        pd.setTitle("Factura no encontrada");
        pd.setDetail("No existe id " + id);
        pd.setType(URI.create(
            "/errores/recurso-no-encontrado"));
        throw new ErrorResponseException(
            HttpStatus.NOT_FOUND, pd, null);
        // --- Fin
    }
}
