// Apartado 2.1.2: PropertySource y su jerarquía
package com.ejemplo;

import java.util.Map;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.env.EnvironmentPostProcessor;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.MapPropertySource;

public class VaultPropertyLoader
    implements EnvironmentPostProcessor {

    @Override
    public void postProcessEnvironment(
            ConfigurableEnvironment env,
            SpringApplication app) {
        Map<String, Object> props =
            Map.of("db.password", "s3cret");
        env.getPropertySources().addFirst(
            new MapPropertySource(
                "vault", props));
    }
}
