// Añadido: prueba del apartado 1.4.2.
package com.ejemplo;

import static org.assertj.core.api.Assertions.assertThat;

import javax.sql.DataSource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.AutoConfigurations;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;
import org.springframework.cache.CacheManager;
import org.springframework.jdbc.datasource.SimpleDriverDataSource;

class CondicionesTest {

    private final ApplicationContextRunner runner = new ApplicationContextRunner();

    @Test
    void app_cache_enabled_apaga_la_cache() {
        runner.withUserConfiguration(CacheConfiguration.class)
            .run(ctx -> assertThat(ctx).hasSingleBean(CacheManager.class));
        runner.withUserConfiguration(CacheConfiguration.class)
            .withPropertyValues("app.cache.enabled=false")
            .run(ctx -> assertThat(ctx).doesNotHaveBean(CacheManager.class));
    }

    @Test
    void el_datasource_propio_manda() {
        var auto = AutoConfigurations.of(MiDataSourceAutoConfiguration.class);
        runner.withConfiguration(auto)
            .withPropertyValues("spring.datasource.url=jdbc:h2:mem:condiciones")
            .run(ctx -> assertThat(ctx).hasBean("dataSource"));
        var propio = new SimpleDriverDataSource();
        runner.withConfiguration(auto).withBean(DataSource.class, () -> propio)
            .run(ctx -> assertThat(ctx.getBean(DataSource.class)).isSameAs(propio));
    }
}
