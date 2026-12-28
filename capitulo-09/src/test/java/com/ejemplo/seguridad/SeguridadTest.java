// Añadido: prueba del apartado 9.9.1.
package com.ejemplo.seguridad;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class SeguridadTest {

    @Autowired
    MockMvc mvc;
    @MockitoBean
    JwtDecoder decoder;

    @Test
    void solo_lo_publico_entra_sin_token() throws Exception {
        mvc.perform(get("/api/public/hola")).andExpect(status().isOk());
        mvc.perform(get("/api/privado")).andExpect(status().isUnauthorized());
        mvc.perform(get("/api/privado").with(jwt())).andExpect(status().isOk());
    }
}
