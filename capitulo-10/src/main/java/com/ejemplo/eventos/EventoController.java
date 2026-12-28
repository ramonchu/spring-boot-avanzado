// Apartado 10.9.1: Server-Sent Events con Spring Boot
package com.ejemplo.eventos;

import org.springframework.http.MediaType;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@RestController
@RequestMapping("/api/eventos")
public class EventoController {

    private final SseService sseService;
    public EventoController(SseService s) {
        this.sseService = s;
    }

    @GetMapping(
        value = "/stream",
        produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter stream(
            Authentication auth) {
        SseEmitter emitter =
            new SseEmitter(Long.MAX_VALUE);
        // Registrar el emitter para enviar
        // eventos cuando ocurran
        sseService.registrar(
            auth.getName(), emitter);
        return emitter;
    }
}
