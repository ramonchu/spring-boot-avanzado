// Añadido: el texto lo da por hecho
package com.ejemplo.reactivo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.reactive.function.client.WebClient;

@SpringBootApplication
public class ReactivoApplication {

    public static void main(String[] args) {
        SpringApplication.run(ReactivoApplication.class, args);
    }

    @Bean
    WebClient webClient(WebClient.Builder builder, @Value("${catalogo.url}") String url) {
        return builder.baseUrl(url).build();
    }
}
