// Apartado 10.8.1: Configuración de CORS en Spring
// Apartado 10.8.2: Configuración de CORS en producción
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo.seguridad;

import java.util.List;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

@Configuration
public class CorsConfig {

    // --- Del libro, 10.8.1
    @Bean @Profile("dev")
    CorsConfigurationSource
            corsConfigurationSource() {
        var c = new CorsConfiguration();
        c.addAllowedOrigin(
            "http://localhost:3000");
        c.addAllowedMethod("*");
        c.addAllowedHeader("*");
        c.setAllowCredentials(true);
        var s =
          new UrlBasedCorsConfigurationSource();
        s.registerCorsConfiguration(
            "/api/**", c);
        return s;
    }
    // --- Fin

    // --- Del libro, 10.8.2
    @Bean("corsConfigurationSource")
    @Profile("prod")
    CorsConfigurationSource corsSourceProd() {
        var c = new CorsConfiguration();
        // Solo el dominio de producción
        c.setAllowedOrigins(List.of(
            "https://app.miempresa.com",
            "https://www.miempresa.com"
        ));
        // Solo los métodos necesarios
        c.setAllowedMethods(List.of(
            "GET", "POST", "PUT",
            "PATCH", "DELETE", "OPTIONS"
        ));
        // Solo las cabeceras necesarias
        c.setAllowedHeaders(List.of(
            "Authorization",
            "Content-Type",
            "X-Requested-With",
            "X-XSRF-TOKEN"
        ));
        // Exponer cabeceras personalizadas al cliente
        c.setExposedHeaders(List.of(
            "Location",
            "X-RateLimit-Remaining"
        ));
        c.setAllowCredentials(true);
        // Tiempo que el navegador puede cachear
        // el preflight
        c.setMaxAge(3600L);
        var s =
          new UrlBasedCorsConfigurationSource();
        s.registerCorsConfiguration(
            "/api/**", c);
        return s;
    }
    // --- Fin
}
