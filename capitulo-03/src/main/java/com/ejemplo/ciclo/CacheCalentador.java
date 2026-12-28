// Apartado 3.8.1: Callbacks de inicialización y destrucción
package com.ejemplo.ciclo;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

@Component
public class CacheCalentador
    implements InitializingBean {

    @PostConstruct
    void init() { /* se ejecuta 1.º */ }

    @Override
    public void afterPropertiesSet() {
        /* se ejecuta 2.º */
    }

    @PreDestroy
    void limpiar() { /* al cerrar ctx */ }
}
