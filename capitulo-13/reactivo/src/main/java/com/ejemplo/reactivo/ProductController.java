// Apartado 13.7.2: Respuestas reactivas con WebFlux
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo.reactivo;

import java.time.Duration;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final WebClient webClient;

    public ProductController(WebClient webClient) {
        this.webClient = webClient;
    }

    // --- Del libro, 13.7.2
    @GetMapping("/{id}")
    public Mono<Product> findById(
        @PathVariable Long id) {
      return webClient.get()
          .uri("/{id}", id)
          .retrieve()
          .bodyToMono(Product.class)
          .timeout(Duration.ofSeconds(3))
          .onErrorResume(e -> Mono.empty());
    }
    // --- Fin
}
