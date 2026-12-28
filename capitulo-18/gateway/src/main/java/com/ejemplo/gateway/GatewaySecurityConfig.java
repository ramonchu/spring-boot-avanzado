// Apartado 18.5.2: Rate limiting y seguridad
package com.ejemplo.gateway;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
@EnableWebFluxSecurity
public class GatewaySecurityConfig {

    @Bean
    public SecurityWebFilterChain
            securityChain(
            ServerHttpSecurity http) {
        http
            .authorizeExchange(auth -> auth
                .pathMatchers(
                    "/api/publico/**")
                    .permitAll()
                .anyExchange()
                    .authenticated())
            .oauth2ResourceServer(oauth2 ->
                oauth2.jwt(
                    Customizer.withDefaults()))
            .csrf(ServerHttpSecurity
                .CsrfSpec::disable);
        return http.build();
    }
}
