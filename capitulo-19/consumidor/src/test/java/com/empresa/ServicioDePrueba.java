// Añadido: responde por cada ruta y cuenta las peticiones.
package com.empresa;

import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.InetSocketAddress;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

class ServicioDePrueba {

    final AtomicInteger peticiones = new AtomicInteger();
    final HttpServer servidor;

    ServicioDePrueba(Map<String, String> respuestas) {
        try {
            servidor = HttpServer.create(new InetSocketAddress("localhost", 0), 0);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        servidor.createContext("/", ex -> {
            peticiones.incrementAndGet();
            var json = respuestas.get(ex.getRequestURI().toString());
            var texto = json == null ? new byte[0] : json.getBytes();
            ex.getResponseHeaders().add("Content-Type", "application/json");
            ex.sendResponseHeaders(json == null ? 503 : 200, texto.length == 0 ? -1 : texto.length);
            ex.getResponseBody().write(texto);
            ex.close();
        });
        servidor.start();
    }

    String url() {
        return "http://localhost:" + servidor.getAddress().getPort();
    }
}
