// Apartado 13.4.3: Invalidación basada en eventos
package com.ejemplo.kafka;

import com.ejemplo.catalogo.Product;
import com.ejemplo.catalogo.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

// Productor: publica la invalidación
@Service
@RequiredArgsConstructor
public class ProductoService {

    private final ProductRepository repo;
    private final KafkaTemplate<String, String> kafka;

    @CacheEvict(value = "products",
        key = "#p.id")
    public void actualizar(Product p) {
        repo.save(p);
        kafka.send("cache-invalidation",
            "products:" + p.getId());
    }
}
