// Añadido: prueba de los apartados 18.3 y 18.6, sin Eureka ni Config Server.
package com.ejemplo.pedidos;

import static org.assertj.core.api.Assertions.assertThat;

import com.sun.net.httpserver.HttpServer;
import io.github.resilience4j.circuitbreaker.CircuitBreaker;
import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;

@SpringBootTest(properties = {"spring.cloud.config.enabled=false", "eureka.client.enabled=false",
    "pedidos.max-lineas=100", "pedidos.timeout-confirmacion=PT10M"})
class ResilienciaTest {

    static HttpServer servidor;
    static final AtomicInteger llamadas = new AtomicInteger();

    // El producto 1 responde; el 2 falla siempre
    @DynamicPropertySource
    static void inventario(DynamicPropertyRegistry registro) throws IOException {
        servidor = HttpServer.create(new InetSocketAddress("localhost", 0), 0);
        servidor.createContext("/api/stock/1", ex -> {
            var json = "{\"productoId\":1,\"cantidad\":10,\"conocido\":true}".getBytes();
            ex.getResponseHeaders().add("Content-Type", "application/json");
            ex.sendResponseHeaders(200, json.length);
            ex.getResponseBody().write(json);
            ex.close();
        });
        servidor.createContext("/api/stock/2", ex -> {
            llamadas.incrementAndGet();
            ex.sendResponseHeaders(500, -1);
            ex.close();
        });
        servidor.start();
        registro.add("spring.cloud.discovery.client.simple.instances.inventario-service[0].uri",
            () -> "http://localhost:" + servidor.getAddress().getPort());
    }

    @AfterAll
    static void parar() {
        servidor.stop(0);
    }

    @Autowired
    InventarioService inventario;
    @Autowired
    PedidoOrchestrator orquestador;
    @Autowired
    PedidoConfig config;
    @Autowired
    CircuitBreakerRegistry circuitos;

    @Test
    void resuelve_el_nombre_del_servicio() {
        assertThat(orquestador.consultarInventario(1L).cantidad()).isEqualTo(10);
        assertThat(config.getMaxLineas()).isEqualTo(100);
    }

    @Test
    void el_pago_va_en_su_pool() {
        assertThat(orquestador.procesarPago(new PagoRequest(1L, 10)).join().estado())
            .contains("bulkhead-pagos");
    }

    @Test
    void reintenta_responde_el_fallback_y_abre_el_circuito() {
        assertThat(inventario.consultarStock(1L).join().conocido()).isTrue();
        llamadas.set(0);
        assertThat(inventario.consultarStock(2L).join()).isEqualTo(StockDto.desconocido(2L));
        assertThat(llamadas).hasValue(3);
        for (int i = 0; i < 3; i++) {
            inventario.consultarStock(2L).join();
        }
        assertThat(circuitos.circuitBreaker("inventario").getState())
            .isEqualTo(CircuitBreaker.State.OPEN);
    }
}
