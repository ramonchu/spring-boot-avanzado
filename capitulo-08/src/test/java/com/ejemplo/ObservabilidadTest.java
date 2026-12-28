// Añadido: prueba de los apartados 8.2 a 8.6.
package com.ejemplo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.allOf;
import static org.hamcrest.Matchers.containsString;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import io.micrometer.core.instrument.MeterRegistry;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.actuate.observability.AutoConfigureObservability;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest(properties = {
    "management.endpoints.web.exposure.include=health,prometheus,features",
    "spring.security.user.name=ana", "spring.security.user.password=clave"})
@AutoConfigureObservability(tracing = false)
@AutoConfigureMockMvc
class ObservabilidadTest {

    @Autowired
    MockMvc mvc;
    @Autowired
    PaymentService pagos;
    @Autowired
    MeterRegistry registro;

    @Test
    void los_detalles_de_health_solo_se_ven_autenticado() throws Exception {
        mvc.perform(get("/actuator/health"))
            .andExpect(jsonPath("$.status").value("UP"))
            .andExpect(jsonPath("$.components").doesNotExist());
        mvc.perform(get("/actuator/health").with(httpBasic("ana", "clave")))
            .andExpect(jsonPath("$.components.cache.details.count").value(1));
    }

    @Test
    void un_endpoint_propio() throws Exception {
        mvc.perform(post("/actuator/features/pago-rapido")
                .contentType(MediaType.APPLICATION_JSON).content("{\"enabled\":true}"))
            .andExpect(status().isNoContent());
        mvc.perform(get("/actuator/features"))
            .andExpect(jsonPath("$.pago-rapido").value(true));
    }

    @Test
    void las_metricas_llegan_a_prometheus() throws Exception {
        mvc.perform(post("/api/pedidos").header("X-User-Id", "42")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"clienteId\":\"CLI-001\",\"total\":120}"))
            .andExpect(status().isOk());
        assertThat(pagos.charge(new PaymentRequest("tarjeta", 120)).amount()).isEqualTo(120);
        assertThat(registro.get("payment.charge").tag("method", "tarjeta").timer().count())
            .isEqualTo(1);
        mvc.perform(get("/actuator/prometheus"))
            .andExpect(content().string(allOf(
                containsString("orders_placed_total{source=\"api\"} 1.0"),
                containsString("orders_processing_seconds_bucket"),
                containsString("orders_queue 0.0"),
                containsString("http_server_requests_seconds_bucket"),
                containsString("uri=\"/api/pedidos\""),
                containsString("le=\"0.2\""))));
    }
}
