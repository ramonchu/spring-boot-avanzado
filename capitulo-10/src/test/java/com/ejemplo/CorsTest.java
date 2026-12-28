// Añadido: prueba de los apartados 10.8.1 y 10.8.2.
package com.ejemplo;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.options;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

class CorsTest {

    @SpringBootTest
    @AutoConfigureMockMvc
    abstract static class Base {

        @Autowired
        MockMvc mvc;

        ResultActions preflight(String origen) throws Exception {
            return mvc.perform(options("/api/productos").header("Origin", origen)
                .header("Access-Control-Request-Method", "POST"));
        }
    }

    @Nested
    @ActiveProfiles("dev")
    class Desarrollo extends Base {

        @Test
        void permite_vite() throws Exception {
            preflight("http://localhost:3000").andExpect(status().isOk());
        }
    }

    @Nested
    @ActiveProfiles("prod")
    class Produccion extends Base {

        @Test
        void solo_los_dominios_propios() throws Exception {
            preflight("https://app.miempresa.com").andExpect(status().isOk())
                .andExpect(header().string("Access-Control-Max-Age", "3600"));
            preflight("http://localhost:3000").andExpect(status().isForbidden());
        }
    }
}
