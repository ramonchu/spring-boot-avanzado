// Apartado 12.3.2: Manejo de excepciones asíncronas
package com.ejemplo.excepciones;

import lombok.extern.slf4j.Slf4j;
import org.springframework.aop.interceptor.AsyncUncaughtExceptionHandler;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.AsyncConfigurer;
import org.springframework.scheduling.annotation.EnableAsync;

@Configuration @EnableAsync @Slf4j
public class AsyncConfig
        implements AsyncConfigurer {

    @Override
    public AsyncUncaughtExceptionHandler
            getAsyncUncaughtExceptionHandler() {
        return (ex, method, params) -> {
            log.error(
                "Error asíncrono en {}: {}",
                method.getName(),
                ex.getMessage(), ex);
            // alertar al equipo de operaciones
        };
    }
}
