// Añadido: prueba de los apartados 20.4.3 y 20.9.
package com.empresa.pedidos;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.allOf;
import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.actuate.observability.AutoConfigureObservability;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
@AutoConfigureObservability(tracing = false)
@ExtendWith(OutputCaptureExtension.class)
class OperacionTest {

    @Autowired
    MockMvc mvc;

    @Test
    void probes() throws Exception {
        mvc.perform(get("/actuator/health/liveness")).andExpect(status().isOk());
        mvc.perform(get("/actuator/health/readiness")).andExpect(status().isOk());
    }

    @Test
    void logs_y_metricas(CapturedOutput salida) throws Exception {
        mvc.perform(post("/api/pedidos/1/confirmar")).andExpect(status().isNoContent());
        assertThat(salida.getOut().lines().filter(l -> l.contains("Pedido confirmado")))
            .singleElement().asString().contains("\"pedidoId\":\"1\"", "\"ecs\"");
        mvc.perform(get("/api/pedidos/1")).andExpect(jsonPath("$.estado").value("CONFIRMADO"));
        mvc.perform(get("/actuator/prometheus")).andExpect(content().string(allOf(
            containsString("pedidos_confirmados_total 1.0"),
            containsString("pedidos_pendientes 1.0"),
            containsString("pedidos_tiempo_confirmacion_seconds{quantile=\"0.99\"}"),
            containsString("le=\"0.2\""))));
    }
}
