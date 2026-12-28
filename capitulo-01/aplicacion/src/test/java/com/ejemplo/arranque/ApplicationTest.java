// Añadido: prueba de los apartados 1.2 a 1.7.
package com.ejemplo.arranque;

import static org.assertj.core.api.Assertions.assertThat;

import com.ejemplo.miservicio.MiServicio;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.cache.CacheManager;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@ActiveProfiles("dev")
class ApplicationTest {

    @Autowired
    ServicioDescubrimiento descubrimiento;
    @Autowired
    MiServicio miServicio;
    @Autowired
    CacheManager caches;
    @Autowired
    TestRestTemplate http;

    @Test
    void el_listener_registra_la_instancia_al_estar_lista() {
        assertThat(descubrimiento.direccion("mi-servicio")).isEqualTo("localhost:8080");
    }

    @Test
    void el_starter_lee_application_yml() {
        assertThat(miServicio).isEqualTo(new MiServicio("https://api.ejemplo.com", 5000));
    }

    @Test
    void la_cache_se_configura_sola() {
        assertThat(caches.getCacheNames()).containsExactlyInAnyOrder("usuarios", "productos");
    }

    @Test
    void conditions_explica_la_autoconfiguracion() {
        // TestRestTemplate ya incluye el context-path /api
        assertThat(http.getForObject("/actuator/conditions", String.class))
            .contains("MiServicioAutoConfiguration", "MiDataSourceAutoConfiguration");
    }
}
