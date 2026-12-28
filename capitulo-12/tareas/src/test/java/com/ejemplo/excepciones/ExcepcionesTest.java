// Añadido: prueba del apartado 12.3.2.
package com.ejemplo.excepciones;

import static org.assertj.core.api.Assertions.assertThat;
import static org.awaitility.Awaitility.await;

import java.time.Duration;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;

@SpringBootTest
@ExtendWith(OutputCaptureExtension.class)
class ExcepcionesTest {

    @Autowired
    ExcepcionesApplication.Avisos avisos;

    @Test
    void el_fallo_llega_al_manejador(CapturedOutput salida) {
        avisos.enviar();
        await().atMost(Duration.ofSeconds(5)).untilAsserted(() ->
            assertThat(salida).contains("Error asíncrono en enviar: sin conexión"));
    }
}
