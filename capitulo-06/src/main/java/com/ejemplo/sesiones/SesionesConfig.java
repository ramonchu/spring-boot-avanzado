// Apartado 6.3.3: Gestión de sesiones: stateful vs stateless
// Apartado 6.6.4: Protección contra ataques comunes
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo.sesiones;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SesionesConfig {

    // API sin sesiones
    @Bean
    @Order(1)
    SecurityFilterChain sinSesion(HttpSecurity http) throws Exception {
        http.securityMatcher("/api/**")
            .authorizeHttpRequests(auth -> auth.anyRequest().authenticated())
            .httpBasic(Customizer.withDefaults());
        // --- Del libro, 6.3.3
        // Configuración para APIs stateless con JWT
        http
            .sessionManagement(s -> s
                .sessionCreationPolicy(
                    SessionCreationPolicy.STATELESS))
            // sin cookies de sesión, no hay CSRF
            .csrf(csrf -> csrf.disable());
        // --- Fin
        return http.build();
    }

    // Aplicación con sesiones
    @Bean
    @Order(2)
    SecurityFilterChain conSesion(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(auth -> auth.anyRequest().authenticated())
            .formLogin(Customizer.withDefaults());
        // --- Del libro, 6.6.4
        http.sessionManagement(s -> s
            .sessionFixation().migrateSession()
            .maximumSessions(1));
        // --- Fin
        return http.build();
    }
}
