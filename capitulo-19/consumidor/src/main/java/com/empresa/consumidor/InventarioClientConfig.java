// Apartado 19.3.4: Declarative clients con @HttpExchange
package com.empresa.consumidor;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

@Configuration
public class InventarioClientConfig {

    @Bean
    public InventarioHttpClient
            inventarioClient(
            RestClient.Builder builder) {
        RestClient restClient = builder
            .baseUrl(
                "http://inventario-service")
            .build();
        RestClientAdapter adapter =
            RestClientAdapter.create(
                restClient);
        HttpServiceProxyFactory factory =
            HttpServiceProxyFactory
                .builderFor(adapter)
                .build();
        return factory.createClient(
            InventarioHttpClient.class);
    }
}
