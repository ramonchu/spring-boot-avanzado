// Añadido: prueba de los apartados 13.2.3 y 13.4.3.
package com.ejemplo;

import static org.assertj.core.api.Assertions.assertThat;

import com.ejemplo.catalogo.CatalogoApplication;
import com.ejemplo.catalogo.ProductService;
import com.ejemplo.eventos.CacheInvalidListener;
import com.ejemplo.eventos.ProductWriter;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cache.CacheManager;

class VariantesTest {

    @Nested
    @SpringBootTest(classes = {CatalogoApplication.class,
        com.ejemplo.caffeine.CacheConfig.class})
    class Caffeine {

        @Autowired
        ProductService productos;
        @Autowired
        CacheManager caches;

        @Test
        void guarda_en_la_cache() {
            productos.findById(1L);
            assertThat(caches.getCache("products").get(1L)).isNotNull();
        }
    }

    @Nested
    @SpringBootTest(classes = {CatalogoApplication.class, ProductWriter.class,
        CacheInvalidListener.class})
    class Eventos {

        @Autowired
        ProductService productos;
        @Autowired
        ProductWriter escritor;
        @Autowired
        CacheManager caches;

        @Test
        void el_evento_vacia_la_entrada() {
            var p = productos.findById(1L);
            escritor.save(p);
            assertThat(caches.getCache("products").get(1L)).isNull();
        }
    }
}
