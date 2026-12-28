// Añadido: prueba de los apartados 5.2 a 5.7.
package com.ejemplo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.awaitility.Awaitility.await;
import static org.hamcrest.Matchers.containsString;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.options;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.ejemplo.validacion.NifValido;
import jakarta.validation.Validation;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
@ExtendWith(OutputCaptureExtension.class)
class SpringMvcTest {

    @Autowired
    MockMvc mvc;

    @Test
    void rest_devuelve_json_y_controller_una_vista(CapturedOutput salida) throws Exception {
        // Jackson en snake_case y con las fechas en ISO (apartado 5.3.1)
        mvc.perform(get("/api/productos/1"))
            .andExpect(jsonPath("$.precio_base").value(49.99))
            .andExpect(jsonPath("$.fecha_alta").value("2026-01-15"));
        assertThat(salida).contains("GET /api/productos/1");
        mvc.perform(get("/productos/1"))
            .andExpect(content().string(containsString("<h1>Teclado</h1>")));
    }

    @Test
    void crear_un_pedido_devuelve_su_uri() throws Exception {
        mvc.perform(post("/api/pedidos").contentType(MediaType.APPLICATION_JSON)
                .content("{\"cliente_id\":\"CLI-001\"}"))
            .andExpect(status().isCreated())
            .andExpect(header().string("Location", "/api/pedidos/1"));
        mvc.perform(get("/api/pedidos")).andExpect(jsonPath("$[0].cliente_id").value("CLI-001"));
    }

    @Test
    void los_errores_son_problem_detail() throws Exception {
        mvc.perform(get("/api/facturas/7")).andExpect(status().isNotFound())
            .andExpect(jsonPath("$.title").value("Factura no encontrada"))
            .andExpect(jsonPath("$.type").value("/errores/recurso-no-encontrado"));
        mvc.perform(get("/api/productos/9")).andExpect(status().isNotFound())
            .andExpect(jsonPath("$.detail").value("No existe el producto 9"));
        mvc.perform(get("/no-existe")).andExpect(status().isNotFound());
        mvc.perform(post("/api/clientes").contentType(MediaType.APPLICATION_JSON)
                .content("{\"nombre\":\"\",\"correo\":\"x\",\"edad\":17}"))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.errores.length()").value(3));
    }

    @Test
    void preauthorize_no_acaba_en_500() throws Exception {
        mvc.perform(delete("/api/productos/1")).andExpect(status().isUnauthorized());
        mvc.perform(delete("/api/productos/1").with(httpBasic("ana", "clave")))
            .andExpect(status().isForbidden());
    }

    @Test
    void streaming_y_sse() throws Exception {
        var reporte = mvc.perform(get("/api/reportes/5/stream")).andReturn();
        reporte.getAsyncResult(5_000);
        assertThat(reporte.getResponse().getContentAsString(StandardCharsets.UTF_8))
            .contains("reporte 5, línea 3\n");
        var eventos = mvc.perform(get("/api/eventos")).andReturn();
        await().untilAsserted(() -> assertThat(eventos.getResponse().getContentAsString())
            .contains("id:1", "event:actualizacion", "data:{\"valor\":1}"));
    }

    @Test
    void cors() throws Exception {
        for (String ruta : List.of("/api/pedidos", "/api/productos")) {
            mvc.perform(options(ruta).header("Origin", "https://app.miempresa.com")
                    .header("Access-Control-Request-Method", "GET"))
                .andExpect(header().string("Access-Control-Allow-Origin",
                    "https://app.miempresa.com"));
            mvc.perform(options(ruta).header("Origin", "https://otra.com")
                    .header("Access-Control-Request-Method", "GET"))
                .andExpect(status().isForbidden());
        }
    }

    @Test
    void el_resolver_entrega_el_usuario() throws Exception {
        mvc.perform(get("/api/yo").header("X-User-Id", "42"))
            .andExpect(jsonPath("$.id").value(42));
        mvc.perform(get("/api/yo")).andExpect(status().isUnauthorized());
    }

    record Persona(@NifValido String nif) {
    }

    @Test
    void nif_y_nie() {
        try (var fabrica = Validation.buildDefaultValidatorFactory()) {
            var v = fabrica.getValidator();
            assertThat(v.validate(new Persona("12345678Z"))).isEmpty();
            assertThat(v.validate(new Persona("X1234567L"))).isEmpty();
            assertThat(v.validate(new Persona("12345678A"))).singleElement()
                .satisfies(e -> assertThat(e.getMessage()).isEqualTo("NIF no válido"));
        }
    }
}
