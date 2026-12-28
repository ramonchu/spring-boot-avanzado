// Apartado 2.1.2: PropertySource y su jerarquía
package com.ejemplo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@PropertySource(
    "classpath:custom-config.properties"
)
public class CustomPropertyConfig {

    @Value("${app.nombre:MiApp}")
    private String nombre;

    @Bean
    public AppInfo appInfo() {
        return new AppInfo(nombre);
    }
}
