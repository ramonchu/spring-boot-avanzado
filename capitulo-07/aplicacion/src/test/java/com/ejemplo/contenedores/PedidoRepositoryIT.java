// Apartado 7.5.1: Testcontainers para dependencias externas
package com.ejemplo.contenedores;

import static org.assertj.core.api.Assertions.assertThat;

import com.ejemplo.Pedido;
import com.ejemplo.PedidoRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

@SpringBootTest @Testcontainers
class PedidoRepositoryIT {
    @Container
    static PostgreSQLContainer<?> pg =
        new PostgreSQLContainer<>(
            "postgres:16-alpine");

    @DynamicPropertySource
    static void props(
            DynamicPropertyRegistry r) {
        r.add("spring.datasource.url",
            pg::getJdbcUrl);
        r.add("spring.datasource.username",
            pg::getUsername);
        r.add("spring.datasource.password",
            pg::getPassword);
    }
    @Autowired PedidoRepository repo;

    @Test
    void should_persistAndRetrieve() {
        var saved = repo.save(new Pedido(
            null, "CLI-001", "PENDIENTE"));
        assertThat(repo
            .findById(saved.getId()))
            .isPresent();
    }
}
