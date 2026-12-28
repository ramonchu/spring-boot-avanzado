// Añadido: prueba del apartado 14.5.2.
package com.example.myapp;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest(properties = "spring.data.redis.port=1")
@AutoConfigureMockMvc
class ProbesTest {

    @Autowired
    MockMvc mvc;

    @Test
    void sin_redis_esta_vivo_pero_no_listo() throws Exception {
        mvc.perform(get("/actuator/health/liveness")).andExpect(status().isOk());
        mvc.perform(get("/actuator/health/readiness"))
            .andExpect(status().isServiceUnavailable());
    }
}
