// Apartado 10.8.4: Tokens CSRF con React
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo.seguridad;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.security.web.csrf.CookieCsrfTokenRepository;
import org.springframework.security.web.csrf.CsrfTokenRequestAttributeHandler;

@Configuration
public class SecurityConfig {

    @Bean
    SecurityFilterChain cadena(HttpSecurity http) throws Exception {
        // --- Del libro, 10.8.4
        var handler =
            new CsrfTokenRequestAttributeHandler();
        handler.setCsrfRequestAttributeName(null);
        http.csrf(csrf -> csrf
            .csrfTokenRepository(
                CookieCsrfTokenRepository
                    .withHttpOnlyFalse())
            .csrfTokenRequestHandler(handler));
        // --- Fin
        return http
            .cors(Customizer.withDefaults())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/csrf").permitAll()
                .requestMatchers("/api/**").authenticated()
                .anyRequest().permitAll())
            // La página de entrada la pinta React: el servidor solo atiende /api/login
            .formLogin(f -> f.loginPage("/login").loginProcessingUrl("/api/login")
                .successHandler((req, res, auth) -> res.setStatus(204))
                .failureHandler((req, res, e) -> res.setStatus(401)))
            .logout(l -> l.logoutUrl("/api/logout")
                .logoutSuccessHandler((req, res, auth) -> res.setStatus(204)))
            .exceptionHandling(e -> e.authenticationEntryPoint(
                new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)))
            .build();
    }

    // Usuario de prueba: ana, clave
    @Bean
    UserDetailsService usuarios() {
        return new InMemoryUserDetailsManager(
            User.withUsername("ana").password("{noop}clave").roles("USER").build());
    }
}
