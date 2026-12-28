// Apartado 9.8.1: Bean Validation con @Valid
package com.ejemplo.catalogo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public record ProductoCrearDto(
    @NotBlank String nombre,
    @NotNull @Positive BigDecimal precio
) {}
