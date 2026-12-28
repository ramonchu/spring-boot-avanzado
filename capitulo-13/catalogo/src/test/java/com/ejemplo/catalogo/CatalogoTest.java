// Añadido: prueba de los apartados 13.2 a 13.8.
package com.ejemplo.catalogo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import io.micrometer.core.instrument.MeterRegistry;
import jakarta.persistence.EntityManagerFactory;
import java.math.BigDecimal;
import java.util.List;
import java.util.NoSuchElementException;
import org.hibernate.SessionFactory;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.actuate.observability.AutoConfigureObservability;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
    properties = "spring.datasource.hikari.pool-name=catalogo")
@AutoConfigureObservability(tracing = false)
class CatalogoTest {

    @Autowired
    TestRestTemplate http;
    @Autowired
    ProductService productos;
    @Autowired
    ProductRepository repo;
    @Autowired
    ProductRecordRepository records;
    @Autowired
    OrderRepository ordenes;
    @Autowired
    BusinessMetrics negocio;
    @Autowired
    EntityManagerFactory emf;
    @Autowired
    MeterRegistry metricas;

    long consultas(Runnable accion) {
        var e = emf.unwrap(SessionFactory.class).getStatistics();
        long antes = e.getPrepareStatementCount();
        accion.run();
        return e.getPrepareStatementCount() - antes;
    }

    @Test
    void la_segunda_lectura_no_llega_a_la_base_de_datos() {
        assertThat(consultas(() -> productos.findById(1L))).isEqualTo(1);
        assertThat(consultas(() -> productos.findById(1L))).isZero();
        assertThat(metricas.get("cache.gets").tag("cache", "products").tag("result", "hit")
            .functionCounter().count()).isPositive();
        var p = productos.findById(1L);
        p.setPrice(new BigDecimal("55.00"));
        productos.save(p);
        assertThat(consultas(() -> productos.findById(1L))).isZero();
        assertThat(productos.findById(1L).getPrice()).isEqualByComparingTo("55");
    }

    @Test
    void eliminar_vacia_la_entrada() {
        var id = productos.save(new Product("Mesa", "muebles", BigDecimal.TEN)).getId();
        productos.delete(id);
        assertThatThrownBy(() -> productos.findById(id))
            .isInstanceOf(NoSuchElementException.class);
    }

    @Test
    void sin_n_mas_1() {
        for (int i = 0; i < 3; i++) {
            ordenes.save(new Order("ABIERTA", List.of("a", "b")));
        }
        assertThat(consultas(() -> assertThat(ordenes.findByStatus("ABIERTA"))
            .allSatisfy(o -> assertThat(o.getItems()).hasSize(2)))).isEqualTo(1);
    }

    @Test
    void proyecciones() {
        assertThat(repo.findByCategory("informática")).extracting(ProductSummary::getName)
            .contains("Ratón");
        assertThat(records.findByCategory("informática"))
            .extracting(ProductSummaryRecord::name).contains("Ratón");
        assertThat(repo.getCategoryStats()).anyMatch(f -> f[0].equals("informática")
            && ((Number) f[1]).intValue() == 2);
    }

    @Test
    void etag_y_compresion() {
        var primera = http.getForEntity("/products/2", String.class);
        assertThat(primera.getHeaders().getCacheControl())
            .isEqualTo("max-age=1800, must-revalidate");
        var headers = new HttpHeaders();
        headers.setIfNoneMatch(primera.getHeaders().getETag());
        assertThat(http.exchange("/products/2", HttpMethod.GET, new HttpEntity<>(headers),
            String.class).getStatusCode()).isEqualTo(HttpStatus.NOT_MODIFIED);
    }

    @Test
    void metricas_para_prometheus() {
        negocio.orderCreated();
        assertThat(http.getForObject("/actuator/prometheus", String.class)).contains(
            "business_orders_total 1.0", "cache_gets_total{cache=\"products\"", "name=\"products\",result=\"hit\"",
            "hikaricp_connections_max{pool=\"catalogo\"} 10.0");
    }
}
