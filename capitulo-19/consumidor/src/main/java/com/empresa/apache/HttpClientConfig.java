// Apartado 19.3.2: Timeouts: la configuración que más se omite y más importa
package com.empresa.apache;

import java.time.Duration;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.springframework.boot.autoconfigure.web.client.RestClientBuilderConfigurer;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

@Configuration
public class HttpClientConfig {

    @Bean
    public ClientHttpRequestFactory
            requestFactory() {
        // Apache HttpClient con timeouts
        // explícitos y sin los reintentos
        // que hace por su cuenta
        var http = HttpClients.custom()
            .disableAutomaticRetries()
            .build();
        var factory = new
            HttpComponentsClientHttpRequestFactory(
                http);
        factory.setConnectTimeout(
            Duration.ofSeconds(2));
        factory.setReadTimeout(
            Duration.ofSeconds(5));
        return factory;
    }

    @Bean
    @LoadBalanced
    public RestClient.Builder
            restClientBuilder(
            RestClientBuilderConfigurer conf,
            ClientHttpRequestFactory factory) {
        return conf.configure(
                RestClient.builder())
            .requestFactory(factory);
    }
}
