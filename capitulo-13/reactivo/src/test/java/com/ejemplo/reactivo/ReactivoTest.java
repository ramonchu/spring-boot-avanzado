// Añadido: prueba del apartado 13.7.2.
package com.ejemplo.reactivo;

import static org.assertj.core.api.Assertions.assertThat;

import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.reactive.server.WebTestClient;

@SpringBootTest
@AutoConfigureWebTestClient
class ReactivoTest {

    static HttpServer catalogo;

    @DynamicPropertySource
    static void arrancar(DynamicPropertyRegistry registro) throws IOException {
        catalogo = HttpServer.create(new InetSocketAddress("localhost", 0), 0);
        catalogo.createContext("/products/1", ex -> {
            var json = "{\"id\":1,\"name\":\"Teclado\",\"price\":50}".getBytes();
            ex.getResponseHeaders().add("Content-Type", "application/json");
            ex.sendResponseHeaders(200, json.length);
            ex.getResponseBody().write(json);
            ex.close();
        });
        catalogo.start();
        registro.add("catalogo.url",
            () -> "http://localhost:" + catalogo.getAddress().getPort() + "/products");
    }

    @AfterAll
    static void parar() {
        catalogo.stop(0);
    }

    @Autowired
    WebTestClient http;

    @Test
    void lo_encuentra_o_responde_vacio() {
        http.get().uri("/products/1").exchange()
            .expectBody(Product.class).value(p -> assertThat(p.name()).isEqualTo("Teclado"));
        http.get().uri("/products/9").exchange().expectStatus().isOk().expectBody().isEmpty();
    }
}
