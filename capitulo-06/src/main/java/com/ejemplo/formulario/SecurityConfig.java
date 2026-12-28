// Apartado 6.1.1: SecurityFilterChain y el filtro de delegación
// Apartado 6.3.1: UserDetailsService e InMemoryUserDetailsManager
package com.ejemplo.formulario;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(
            HttpSecurity http) throws Exception {
        http
          .authorizeHttpRequests(auth -> auth
            .requestMatchers("/public/**")
              .permitAll()
            .anyRequest().authenticated())
          .formLogin(Customizer.withDefaults());
        return http.build();
    }

    // --- Del libro, 6.3.1
    @Bean
    public UserDetailsService users(
            PasswordEncoder enc) {
        var admin = User.builder()
            .username("admin")
            .password(enc.encode("s3cret"))
            .roles("ADMIN").build();
        return new InMemoryUserDetailsManager(admin);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    // --- Fin
}
