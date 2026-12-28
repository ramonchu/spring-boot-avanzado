// Añadido: el texto lo da por hecho
package com.ejemplo.config;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("native")
class ConfigServerTest {

    @Autowired
    TestRestTemplate http;

    @Test
    void sirve_la_configuracion_de_pedidos() {
        assertThat(http.getForObject("/pedidos-service/produccion", String.class))
            .contains("\"pedidos.max-lineas\":100", "\"pedidos.max-lineas\":50",
                "invalid.spring.datasource.password");
    }
}
