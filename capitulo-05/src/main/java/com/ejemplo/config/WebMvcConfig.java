// Apartado 5.7.2: HandlerInterceptor
// Apartado 5.7.3: HandlerMethodArgumentResolver personalizado
// Apartado 5.4: CORS a nivel de controlador
// Añadido: lo que queda fuera de las marcas «Del libro»
// El texto da esta clase en tres fragmentos; aquí van juntos y con un solo constructor.
package com.ejemplo.config;

import java.util.List;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {
// --- Del libro, 5.7.2
    private final TimingInterceptor timingInterceptor;
// --- Fin
// --- Del libro, 5.7.3
    private final CurrentUserResolver currentUserResolver;
// --- Fin

    public WebMvcConfig(TimingInterceptor timingInterceptor,
            CurrentUserResolver currentUserResolver) {
        this.timingInterceptor = timingInterceptor;
        this.currentUserResolver = currentUserResolver;
    }

// --- Del libro, 5.4
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
            .allowedOrigins("https://app.miempresa.com")
            .allowedMethods("GET", "POST", "PUT", "DELETE")
            .allowedHeaders("*")
            .allowCredentials(true)
            .maxAge(3600);
    }
// --- Fin

// --- Del libro, 5.7.2
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(timingInterceptor)
            .addPathPatterns("/api/**")
            .excludePathPatterns("/api/health");
    }
// --- Fin

// --- Del libro, 5.7.3
    @Override
    public void addArgumentResolvers(
            List<HandlerMethodArgumentResolver> resolvers) {
        resolvers.add(currentUserResolver);
    }
// --- Fin
}
