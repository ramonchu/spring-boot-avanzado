// Apartado 3.6.3: Ámbitos personalizados
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo.ambito;

import org.springframework.beans.factory.config.CustomScopeConfigurer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TenantScopeConfig {

    // --- Del libro, 3.6.3
    @Bean
    static CustomScopeConfigurer scopes() {
        var c = new CustomScopeConfigurer();
        c.addScope("tenant",
            new TenantScope());
        return c;
    }
    // --- Fin
}
