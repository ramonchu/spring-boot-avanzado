// Apartado 6.6.2: CSRF, CORS y cabeceras de seguridad
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo.cabeceras;

import java.util.List;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

@Configuration
public class CabecerasConfig {

    // --- Del libro, 6.6.2
    @Bean
    public SecurityFilterChain secChain(
            HttpSecurity http) throws Exception {
        http
          .csrf(csrf -> csrf.disable())
          .cors(cors -> cors
              .configurationSource(corsSource()))
          .headers(h -> h
              .contentSecurityPolicy(csp -> csp
                .policyDirectives(
                    "default-src 'self'"))
              .frameOptions(f -> f.deny()));
        return http.build();
    }

    @Bean
    public CorsConfigurationSource corsSource() {
        var c = new CorsConfiguration();
        c.setAllowedOrigins(
            List.of("https://miapp.com"));
        c.setAllowedMethods(List.of(
            "GET","POST","PUT","DELETE"));
        c.setAllowedHeaders(List.of(
            "Authorization","Content-Type"));
        var s =
            new UrlBasedCorsConfigurationSource();
        s.registerCorsConfiguration("/**", c);
        return s;
    }
    // --- Fin
}
