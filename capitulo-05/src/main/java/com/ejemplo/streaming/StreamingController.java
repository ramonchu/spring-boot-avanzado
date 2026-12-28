// Apartado 5.3.3: Streaming de respuestas con ResponseBodyEmitter y SseEmitter
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo.streaming;

import java.util.concurrent.ExecutorService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyEmitter;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@RestController
public class StreamingController {

    private final ReporteService svc;
    private final ExecutorService executor;

    StreamingController(ReporteService svc, ExecutorService executor) {
        this.svc = svc;
        this.executor = executor;
    }

    // --- Del libro, 5.3.3
    @GetMapping("/api/reportes/{id}/stream")
    ResponseBodyEmitter streamReporte(
            @PathVariable Long id) {
        var emitter = new ResponseBodyEmitter(60_000L); // timeout 60s
        executor.submit(() -> {
            try {
                // el callback declara throws IOException
                svc.generarPorLineas(id, linea -> {
                    emitter.send(linea + "\n",
                        MediaType.TEXT_PLAIN);
                });
                emitter.complete();
            } catch (Exception e) {
                emitter.completeWithError(e);
            }
        });
        return emitter;
    }
    // --- Fin

    // --- Del libro, 5.3.3
    @GetMapping(
        value = "/api/eventos",
        produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    SseEmitter streamEventos() {
        var emitter = new SseEmitter();
        executor.submit(() -> {
            try {
                for (int i = 0; i < 10; i++) {
                    emitter.send(
                        SseEmitter.event()
                            .id(String.valueOf(i))
                            .name("actualizacion")
                            .data("{\"valor\":" + i + "}")
                            .reconnectTime(3000L));
                    Thread.sleep(1000);
                }
                emitter.complete();
            } catch (Exception e) {
                emitter.completeWithError(e);
            }
        });
        return emitter;
    }
    // --- Fin
}
