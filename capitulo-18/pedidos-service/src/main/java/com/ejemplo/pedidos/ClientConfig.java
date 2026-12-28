// Apartado 18.3.2: Eureka Server y Client
package com.ejemplo.pedidos;

import org.springframework.boot.autoconfigure.web.client.RestClientBuilderConfigurer;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class ClientConfig {

    @Bean
    @LoadBalanced
    public RestClient.Builder
            restClientBuilder(
            RestClientBuilderConfigurer conf) {
        return conf.configure(
            RestClient.builder());
    }
}
