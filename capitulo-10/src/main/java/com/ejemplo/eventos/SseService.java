// Apartado 10.9.1: Server-Sent Events con Spring Boot
package com.ejemplo.eventos;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@Service
public class SseService {

    private final Map<String, SseEmitter> emitters =
        new ConcurrentHashMap<>();

    public void registrar(
            String userId, SseEmitter emitter) {
        emitters.put(userId, emitter);
        emitter.onCompletion(() ->
            emitters.remove(userId, emitter));
        emitter.onTimeout(() ->
            emitters.remove(userId, emitter));
    }

    public void notificar(
            String userId, Object evento) {
        SseEmitter emitter =
            emitters.get(userId);
        if (emitter != null) {
            try {
                emitter.send(
                    SseEmitter.event()
                        .data(evento));
            } catch (IOException e) {
                emitters.remove(
                    userId, emitter);
            }
        }
    }
}
