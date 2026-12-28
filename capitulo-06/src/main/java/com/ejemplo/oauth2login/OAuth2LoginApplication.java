// Añadido: el texto lo da por hecho
package com.ejemplo.oauth2login;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@SpringBootApplication
public class OAuth2LoginApplication {

    public static void main(String[] args) {
        new SpringApplicationBuilder(OAuth2LoginApplication.class)
            .profiles("oauth2login").run(args);
    }

    // El .oauth2Login() que cita el texto
    @Bean
    SecurityFilterChain loginChain(HttpSecurity http) throws Exception {
        return http.authorizeHttpRequests(auth -> auth.anyRequest().authenticated())
            .oauth2Login(Customizer.withDefaults())
            .build();
    }
}
