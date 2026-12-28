// Apartado 2.4.2: Validación de propiedades
package com.ejemplo;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@Validated
@ConfigurationProperties(
    prefix = "app.notificacion"
)
public class NotificacionProperties {

    @NotBlank
    private String smtpHost;

    @Min(1) @Max(65535)
    private int smtpPort = 587;

    private boolean ssl = true;

    // getters y setters para cada campo
    // (requeridos para el binding mutable)

    // Añadido: los getters y setters que pide el comentario
    public String getSmtpHost() {
        return smtpHost;
    }

    public void setSmtpHost(String smtpHost) {
        this.smtpHost = smtpHost;
    }

    public int getSmtpPort() {
        return smtpPort;
    }

    public void setSmtpPort(int smtpPort) {
        this.smtpPort = smtpPort;
    }

    public boolean isSsl() {
        return ssl;
    }

    public void setSsl(boolean ssl) {
        this.ssl = ssl;
    }
}
