// Añadido: prueba del apartado 19.3.3.
package com.empresa.pagos;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class IdempotenciaTest {

    @Autowired
    MockMvc mvc;

    String cobrar(String clave, int estado) throws Exception {
        return mvc.perform(post("/api/pagos/cobrar").header("Idempotency-Key", clave)
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"pedidoId\":1,\"importe\":99.98}"))
            .andExpect(status().is(estado)).andReturn().getResponse().getContentAsString();
    }

    @Test
    void el_reintento_no_cobra_dos_veces() throws Exception {
        var primero = cobrar("a1", 201);
        assertThat(cobrar("a1", 200)).isEqualTo(primero);
        assertThat(cobrar("b2", 201)).isNotEqualTo(primero);
    }
}
