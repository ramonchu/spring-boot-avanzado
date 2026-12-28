// Añadido: prueba del apartado 18.5, con los dos servicios simulados.
package com.ejemplo.gateway;

import static org.springframework.security.test.web.reactive.server.SecurityMockServerConfigurers.mockJwt;

import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.http.HttpStatus;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.reactive.server.WebTestClient;
import org.testcontainers.containers.GenericContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
    properties = "eureka.client.enabled=false")
@AutoConfigureWebTestClient
@Testcontainers
class GatewayIT {

    @Container
    @ServiceConnection(name = "redis")
    static final GenericContainer<?> REDIS =
        new GenericContainer<>("redis:7-alpine").withExposedPorts(6379);

    static HttpServer servicio;

    // Responde con las cabeceras que le llegan
    @DynamicPropertySource
    static void instancias(DynamicPropertyRegistry registro) throws IOException {
        servicio = HttpServer.create(new InetSocketAddress("localhost", 0), 0);
        servicio.createContext("/", ex -> {
            var cabeceras = ex.getRequestHeaders();
            var texto = (cabeceras.getFirst("X-Correlation-Id") + " "
                + cabeceras.getFirst("X-Gateway-Source")).getBytes();
            ex.sendResponseHeaders(200, texto.length);
            ex.getResponseBody().write(texto);
            ex.close();
        });
        servicio.start();
        var simple = "spring.cloud.discovery.client.simple.instances.";
        registro.add(simple + "inventario-service[0].uri",
            () -> "http://localhost:" + servicio.getAddress().getPort());
        // En el puerto 1 no responde nadie: salta el circuit breaker
        registro.add(simple + "pedidos-service[0].uri", () -> "http://localhost:1");
    }

    @AfterAll
    static void parar() {
        servicio.stop(0);
    }

    @Autowired
    WebTestClient http;

    @Test
    void sin_token_no_se_pasa() {
        http.get().uri("/api/pedidos/1").exchange().expectStatus().isUnauthorized();
    }

    @Test
    void reenvia_y_anade_las_cabeceras() {
        http.mutateWith(mockJwt()).get().uri("/api/inventario/1")
            .header("X-Internal", "true").header("X-Correlation-Id", "abc").exchange()
            .expectStatus().isOk().expectBody(String.class).isEqualTo("abc gateway");
    }

    @Test
    void sin_el_servicio_responde_el_fallback() {
        http.mutateWith(mockJwt()).get().uri("/api/pedidos/1").exchange()
            .expectStatus().isEqualTo(HttpStatus.SERVICE_UNAVAILABLE)
            .expectHeader().valueEquals("X-RateLimit-Burst-Capacity", "200");
    }
}
