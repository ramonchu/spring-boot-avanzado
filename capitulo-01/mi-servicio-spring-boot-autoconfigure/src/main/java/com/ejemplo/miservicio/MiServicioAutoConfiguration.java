// Apartado 1.6.2: Crear un starter propio
package com.ejemplo.miservicio;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

// modulo autoconfigure
@AutoConfiguration
@ConditionalOnClass(MiServicio.class)
@EnableConfigurationProperties(
    MiServicioProperties.class
)
public class MiServicioAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public MiServicio miServicio(
            MiServicioProperties props) {
        return new MiServicio(
            props.getUrl(),
            props.getTimeout()
        );
    }
}
