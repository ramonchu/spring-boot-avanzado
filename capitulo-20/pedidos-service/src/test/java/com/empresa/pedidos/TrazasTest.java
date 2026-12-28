// Añadido: prueba del apartado 20.9.3: el span propio cuelga del de la petición y sale hacia el
//   recolector.
package com.empresa.pedidos;

import static org.assertj.core.api.Assertions.assertThat;
import static org.awaitility.Awaitility.await;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import io.opentelemetry.sdk.testing.exporter.InMemorySpanExporter;
import java.time.Duration;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.actuate.observability.AutoConfigureObservability;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
@AutoConfigureObservability(metrics = false)
class TrazasTest {

    @TestConfiguration
    static class Exportador {

        @Bean
        InMemorySpanExporter exportador() {
            return InMemorySpanExporter.create();
        }
    }

    @Autowired
    MockMvc mvc;
    @Autowired
    InMemorySpanExporter exportador;

    @Test
    void el_span_propio() throws Exception {
        mvc.perform(get("/api/pedidos/2")).andExpect(status().isOk());
        await().atMost(Duration.ofSeconds(15)).untilAsserted(() ->
            assertThat(exportador.getFinishedSpanItems()).anySatisfy(s -> {
                assertThat(s.getName()).isEqualTo("pedido.obtener");
                assertThat(s.getAttributes().asMap().toString()).contains("pedido.id=2");
                assertThat(s.getParentSpanContext().isValid()).isTrue();
            }));
    }
}
