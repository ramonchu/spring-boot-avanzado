// Añadido: prueba de los apartados 8.4.4 y 8.5.
package com.ejemplo;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestClient;

@ExtendWith(OutputCaptureExtension.class)
class LogsTest {

    static final String PEDIDO = "{\"clienteId\":\"CLI-001\",\"total\":120}";

    // Arranca la aplicación con esos argumentos y crea un pedido
    void pedir(String... args) throws Exception {
        try (var ctx = SpringApplication.run(Application.class, args)) {
            var puerto = ctx.getEnvironment().getProperty("local.server.port");
            RestClient.create("http://localhost:" + puerto).post().uri("/api/pedidos")
                .header("X-User-Id", "42").contentType(MediaType.APPLICATION_JSON)
                .body(PEDIDO).retrieve().toBodilessEntity();
        }
    }

    @Test
    void en_produccion_json_con_los_campos(CapturedOutput salida) throws Exception {
        pedir("--server.port=0", "--spring.profiles.active=prod");
        assertThat(salida.getOut().lines().filter(l -> l.contains("Pedido procesado")))
            .singleElement().asString()
            .contains("\"pedidoId\":1", "\"clienteId\":\"CLI-001\"", "\"importe\":120.0",
                "\"userId\":\"42\"", "\"traceId\":");
    }

    @Test
    void en_desarrollo_texto(CapturedOutput salida) throws Exception {
        pedir("--server.port=0");
        assertThat(salida).containsPattern("\\d\\d:\\d\\d:\\d\\d INFO +Pedido procesado");
    }

    @Test
    void el_patron_con_la_traza(CapturedOutput salida) throws Exception {
        pedir("--server.port=0", "--logging.config=classpath:logback-traza.xml");
        assertThat(salida).containsPattern("INFO +\\[[0-9a-f]{32},[0-9a-f]{16}\\] "
            + "com.ejemplo.PedidoController - Pedido procesado");
    }
}
