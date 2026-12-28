// Apartado 2.4.3: Inmutabilidad con @ConstructorBinding
package com.ejemplo.inmutable;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.DefaultValue;
import org.springframework.validation.annotation.Validated;

@Validated
@ConfigurationProperties(
    prefix = "app.notificacion"
)
public record NotificacionProperties(
    @NotBlank String smtpHost,
    @DefaultValue("587")
    @Min(1) @Max(65535) int smtpPort,
    boolean ssl
) {
}
