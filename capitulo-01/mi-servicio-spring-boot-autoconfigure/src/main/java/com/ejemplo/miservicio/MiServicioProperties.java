// Añadido: las propiedades que lee la autoconfiguración, con prefijo mi-servicio.
package com.ejemplo.miservicio;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "mi-servicio")
public class MiServicioProperties {

    private String url;
    private int timeout = 1000;

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public int getTimeout() {
        return timeout;
    }

    public void setTimeout(int timeout) {
        this.timeout = timeout;
    }
}
