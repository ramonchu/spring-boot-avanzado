// Añadido: prueba del apartado 6.6.2.
package com.ejemplo.cabeceras;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class CabecerasTest {

    @Autowired
    MockMvc mvc;

    @Test
    void cors_y_cabeceras() throws Exception {
        mvc.perform(get("/datos").header("Origin", "https://miapp.com"))
            .andExpect(header().string("Content-Security-Policy", "default-src 'self'"))
            .andExpect(header().string("X-Frame-Options", "DENY"))
            .andExpect(header().string("Access-Control-Allow-Origin", "https://miapp.com"));
        mvc.perform(get("/datos").header("Origin", "https://otra.com"))
            .andExpect(status().isForbidden());
    }
}
