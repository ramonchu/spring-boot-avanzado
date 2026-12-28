// Apartado 12.2.3: Tasa fija y retraso fijo
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo.tareas;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class TareasPeriodicas {

    // --- Del libro, 12.2.3
    @Scheduled(fixedRate = 5000)
    public void sondear() {}
    @Scheduled(fixedDelay = 10000)
    public void sincronizar() {}
    @Scheduled(fixedRate = 60000,
        initialDelay = 30000)
    public void limpiar() {}
    // --- Fin
}
