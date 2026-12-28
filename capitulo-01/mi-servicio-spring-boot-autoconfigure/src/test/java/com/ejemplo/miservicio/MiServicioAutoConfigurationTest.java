// Añadido: la prueba con ApplicationContextRunner que recomienda el apartado 1.6.1.
package com.ejemplo.miservicio;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.AutoConfigurations;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;

class MiServicioAutoConfigurationTest {

    private final ApplicationContextRunner runner = new ApplicationContextRunner()
        .withConfiguration(AutoConfigurations.of(MiServicioAutoConfiguration.class));

    @Test
    void crea_el_bean_con_las_propiedades() {
        runner.withPropertyValues("mi-servicio.url=https://api.ejemplo.com",
                "mi-servicio.timeout=5000")
            .run(ctx -> assertThat(ctx.getBean(MiServicio.class))
                .isEqualTo(new MiServicio("https://api.ejemplo.com", 5000)));
    }

    @Test
    void respeta_el_bean_de_la_aplicacion() {
        var propio = new MiServicio("http://propio", 1);
        runner.withBean(MiServicio.class, () -> propio)
            .run(ctx -> assertThat(ctx.getBean(MiServicio.class)).isSameAs(propio));
    }
}
