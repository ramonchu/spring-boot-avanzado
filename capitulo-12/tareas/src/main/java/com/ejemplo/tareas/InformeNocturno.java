// Apartado 12.2.1: Configuración y expresiones cron
package com.ejemplo.tareas;

import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component @Slf4j
public class InformeNocturno {
    @Scheduled(cron = "0 0 2 * * *")
    public void generar() {
        log.info("Informe diario");
    }
}
