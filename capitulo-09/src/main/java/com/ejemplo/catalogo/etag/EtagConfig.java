// Apartado 9.1.7: ETags y caché HTTP: control de versiones de recursos
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo.catalogo.etag;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.filter.ShallowEtagHeaderFilter;

@Configuration
public class EtagConfig {

    // --- Del libro, 9.1.7
    @Bean
    public FilterRegistrationBean<ShallowEtagHeaderFilter> etagFilter() {
        var registration = new FilterRegistrationBean<>(
            new ShallowEtagHeaderFilter());
        registration.addUrlPatterns("/api/*");
        return registration;
    }
    // --- Fin
}
