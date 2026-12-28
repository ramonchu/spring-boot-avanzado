// Apartado 9.6.2: Anotaciones de documentación
package com.ejemplo.catalogo.documentacion;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public record ProductoCrearDto(
    @Schema(description = "Nombre del producto",
            example = "Silla ergonómica",
            minLength = 1)
    @NotBlank String nombre,

    @Schema(description = "Precio en euros",
            example = "199.99",
            minimum = "0.01")
    @NotNull @Positive BigDecimal precio
) {}
