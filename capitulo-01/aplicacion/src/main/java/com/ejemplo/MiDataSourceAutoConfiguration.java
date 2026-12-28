// Apartado 1.4.1: El fichero spring.factories y META-INF/spring
package com.ejemplo;

import javax.sql.DataSource;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

// Ejemplo de clase de autoconfiguración
@AutoConfiguration
@ConditionalOnClass(DataSource.class)
@EnableConfigurationProperties(
    DataSourceProperties.class)
public class MiDataSourceAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public DataSource dataSource(
            DataSourceProperties props) {
        return props
            .initializeDataSourceBuilder()
            .build();
    }
}
