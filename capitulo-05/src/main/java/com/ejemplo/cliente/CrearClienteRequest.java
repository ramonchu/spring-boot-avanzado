// Apartado 5.5.1: Bean Validation con @Valid
package com.ejemplo.cliente;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record CrearClienteRequest(
    @NotBlank String nombre,
    @Email String correo,
    @Min(18) int edad) {}
