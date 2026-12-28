// Apartado 6.4.1: Autorización basada en roles y permisos
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo.basededatos;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class RolesConfig {

    // --- Del libro, 6.4.1
    @Bean
    public SecurityFilterChain apiChain(
            HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(auth -> auth
            .requestMatchers("/admin/**")
                .hasRole("ADMIN")
            .requestMatchers("/api/**")
                .hasAnyRole("USER", "ADMIN")
            .requestMatchers(HttpMethod.GET, "/info")
                .permitAll()
            .anyRequest().authenticated());
    // --- Fin
        // Para entrar desde curl o desde el formulario
        http.httpBasic(Customizer.withDefaults())
            .formLogin(Customizer.withDefaults());
    // --- Del libro, 6.4.1
        return http.build();
    }
    // --- Fin
}
