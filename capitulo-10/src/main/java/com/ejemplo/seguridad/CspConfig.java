// Apartado 10.8.3: Content Security Policy para SPAs
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo.seguridad;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.filter.OncePerRequestFilter;

@Configuration
public class CspConfig {

    // --- Del libro, 10.8.3
    @Bean
    public FilterRegistrationBean<OncePerRequestFilter>
            cspFilter() {
        var registration = new FilterRegistrationBean<
                OncePerRequestFilter>(
            new OncePerRequestFilter() {
                @Override
                protected void doFilterInternal(
                        HttpServletRequest req,
                        HttpServletResponse res,
                        FilterChain chain)
                        throws ServletException,
                               IOException {
                    res.setHeader(
                        "Content-Security-Policy",
                        String.join("; ",
                            "default-src 'self'",
                            "script-src 'self'",
                            "style-src 'self' " +
                                "'unsafe-inline'",
                            "img-src 'self' data: " +
                                "https:",
                            "font-src 'self'",
                            "connect-src 'self' " +
                                "https://api.miempresa.com",
                            "frame-ancestors 'none'"
                        )
                    );
                    chain.doFilter(req, res);
                }
            });
        registration.addUrlPatterns("/*");
        return registration;
    }
    // --- Fin
}
