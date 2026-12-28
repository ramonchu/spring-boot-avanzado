// Añadido: el texto lo da por hecho
package com.ejemplo.eureka;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class EurekaServerTest {

    @Autowired
    TestRestTemplate http;

    @Test
    void responde_el_registro() {
        assertThat(http.getForEntity("/eureka/apps", String.class).getStatusCode())
            .isEqualTo(HttpStatus.OK);
    }
}
