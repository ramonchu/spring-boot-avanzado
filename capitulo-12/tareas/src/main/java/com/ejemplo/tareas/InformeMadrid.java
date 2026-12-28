// Apartado 12.2.2: Gestión de zonas horarias en expresiones cron
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo.tareas;

import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class InformeMadrid {

    // --- Del libro, 12.2.2
    @Scheduled(
        cron = "0 0 2 * * *",
        zone = "Europe/Madrid")
    public void informeNocturno() {
        log.info("Ejecutando a las 2:00 Madrid");
    }
    // --- Fin
}
