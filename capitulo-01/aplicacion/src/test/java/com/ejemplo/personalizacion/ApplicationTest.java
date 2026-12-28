// Añadido: prueba del apartado 1.2.2.
package com.ejemplo.personalizacion;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;

@ExtendWith(OutputCaptureExtension.class)
class ApplicationTest {

    @Test
    void arranca_sin_banner_y_con_su_perfil(CapturedOutput salida) {
        System.setProperty("server.port", "0");
        try {
            Application.main(new String[0]);
        } finally {
            System.clearProperty("server.port");
        }
        assertThat(MiListener.avisos).isEqualTo(1);
        assertThat(salida).doesNotContain(":: Spring Boot ::")
            .contains("profile is active: \"produccion\"");
    }
}
