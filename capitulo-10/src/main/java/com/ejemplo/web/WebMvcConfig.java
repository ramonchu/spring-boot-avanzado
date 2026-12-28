// Apartado 10.7.2: Estrategias de caché para assets estáticos
package com.ejemplo.web;

import java.util.concurrent.TimeUnit;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.CacheControl;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(
            ResourceHandlerRegistry registry) {
        // Assets con hash en el nombre: caché agresiva
        registry.addResourceHandler("/assets/**")
            .addResourceLocations(
                "classpath:/static/assets/")
            .setCacheControl(CacheControl
                .maxAge(365, TimeUnit.DAYS)
                .cachePublic()
                .immutable());

        // index.html: sin caché (siempre fresco)
        registry.addResourceHandler("/index.html")
            .addResourceLocations(
                "classpath:/static/")
            .setCacheControl(CacheControl
                .noCache()
                .mustRevalidate());
    }
}
