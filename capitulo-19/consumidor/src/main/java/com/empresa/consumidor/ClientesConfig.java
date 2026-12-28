// Apartado 19.3.1: RestClient y WebClient
package com.empresa.consumidor;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.autoconfigure.web.client.RestClientBuilderConfigurer;
import org.springframework.boot.web.reactive.function.client.WebClientCustomizer;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class ClientesConfig {

    @Bean
    @LoadBalanced
    public RestClient.Builder
            restClientBuilder(
            RestClientBuilderConfigurer conf) {
        return conf.configure(
                RestClient.builder())
            .defaultHeader(
                "Accept",
                "application/json");
    }

    @Bean
    @LoadBalanced
    public WebClient.Builder
            webClientBuilder(
            ObjectProvider<WebClientCustomizer>
                customizers) {
        var builder = WebClient.builder();
        customizers.orderedStream()
            .forEach(c ->
                c.customize(builder));
        return builder;
    }
}
