// Apartado 3.6.1: Singleton, prototype y ámbitos web
package com.ejemplo.ambito;

import java.util.ArrayList;
import java.util.List;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;

@Component
@Scope(value = "request",
    proxyMode =
        ScopedProxyMode.TARGET_CLASS)
public class RequestAudit {

    private final List<String> eventos =
        new ArrayList<>();

    public void registrar(String ev) {
        eventos.add(ev);
    }

    // Añadido
    public List<String> eventos() {
        return eventos;
    }
}
