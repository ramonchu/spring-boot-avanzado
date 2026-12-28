// Apartado 3.2.2: Registro y resolución de beans
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo.registro;

import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.GenericApplicationContext;

@Configuration
public class RegistroConfig {

    // --- Del libro, 3.2.2
    @Bean
    ApplicationRunner registrar(
            GenericApplicationContext ctx) {
        return args -> {
            ctx.registerBean("auditor",
                Auditor.class,
                () -> new Auditor("sistema"));
            ctx.getBean(Auditor.class)
                .registrar("Inicio");
        };
    }
    // --- Fin
}
