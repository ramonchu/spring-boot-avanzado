// Añadido: prueba de los apartados 2.1 a 2.6.
package com.ejemplo;

import static org.assertj.core.api.Assertions.assertThat;

import com.ejemplo.almacen.AlmacenConfig;
import com.ejemplo.almacen.AlmacenService;
import com.ejemplo.condicion.ConditionalOnDatabase;
import org.junit.jupiter.api.Test;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

class ConfiguracionTest {

    private final ApplicationContextRunner runner = new ApplicationContextRunner();

    @Configuration
    @EnableConfigurationProperties(NotificacionProperties.class)
    static class Mutable {
    }

    @Configuration
    @EnableConfigurationProperties(com.ejemplo.inmutable.NotificacionProperties.class)
    static class Inmutable {
    }

    @Configuration
    static class ConBaseDeDatos {

        @Bean
        @ConditionalOnDatabase
        String hayBaseDeDatos() {
            return "sí";
        }
    }

    @Test
    void la_aplicacion_lee_todas_las_fuentes() {
        try (var ctx = SpringApplication.run(Application.class)) {
            assertThat(ctx.getEnvironment().getActiveProfiles())
                .containsExactly("dev", "dev-tools", "h2");
            assertThat(ctx.getBean(AppInfo.class).nombre()).isEqualTo("Tienda");
            assertThat(ctx.getEnvironment().getProperty("db.password")).isEqualTo("s3cret");
            var p = ctx.getBean(NotificacionProperties.class);
            assertThat(p.getSmtpHost()).isEqualTo("correo.empresa.com");
            assertThat(p.getSmtpPort()).isEqualTo(465);
        }
    }

    @Test
    void el_argumento_gana_al_fichero() {
        try (var ctx = SpringApplication.run(Application.class,
                "--app.notificacion.smtp-port=2525")) {
            assertThat(ctx.getBean(NotificacionProperties.class).getSmtpPort()).isEqualTo(2525);
        }
    }

    @Test
    void sin_smtp_host_no_arranca() {
        runner.withUserConfiguration(Mutable.class).run(ctx ->
            assertThat(ctx.getStartupFailure()).rootCause().hasMessageContaining("smtpHost"));
    }

    @Test
    void el_record_aplica_el_puerto_por_defecto() {
        runner.withUserConfiguration(Inmutable.class)
            .withPropertyValues("app.notificacion.smtp-host=correo")
            .run(ctx -> assertThat(ctx.getBean(
                    com.ejemplo.inmutable.NotificacionProperties.class).smtpPort())
                .isEqualTo(587));
    }

    @Test
    void la_propiedad_elige_el_almacen() {
        runner.withUserConfiguration(AlmacenConfig.class)
            .run(ctx -> assertThat(ctx.getBean(AlmacenService.class).destino())
                .isEqualTo("local"));
        runner.withUserConfiguration(AlmacenConfig.class)
            .withPropertyValues("app.storage.type=s3")
            .run(ctx -> assertThat(ctx.getBean(AlmacenService.class).destino())
                .isEqualTo("s3"));
    }

    @Test
    void el_bean_solo_existe_si_la_base_de_datos_responde() {
        runner.withUserConfiguration(ConBaseDeDatos.class)
            .run(ctx -> assertThat(ctx).doesNotHaveBean("hayBaseDeDatos"));
        runner.withUserConfiguration(ConBaseDeDatos.class)
            .withPropertyValues("spring.datasource.url=jdbc:h2:mem:condicion")
            .run(ctx -> assertThat(ctx).hasBean("hayBaseDeDatos"));
    }
}
