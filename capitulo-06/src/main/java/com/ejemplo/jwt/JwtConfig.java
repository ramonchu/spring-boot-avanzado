// Apartado 6.5.1: Resource Server con JWT
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo.jwt;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class JwtConfig {

    // --- Del libro, 6.5.1
    @Bean
    public SecurityFilterChain jwtChain(
            HttpSecurity http) throws Exception {
        http
          .authorizeHttpRequests(auth -> auth
              .anyRequest().authenticated())
          .oauth2ResourceServer(oauth2 ->
              oauth2.jwt(Customizer.withDefaults()));
        return http.build();
    }

    @Bean
    public JwtAuthenticationConverter jwtConv() {
        var e =
            new JwtGrantedAuthoritiesConverter();
        e.setAuthorityPrefix("ROLE_");
        e.setAuthoritiesClaimName("roles");
        var c = new JwtAuthenticationConverter();
        c.setJwtGrantedAuthoritiesConverter(e);
        return c;
    }
    // --- Fin
}
