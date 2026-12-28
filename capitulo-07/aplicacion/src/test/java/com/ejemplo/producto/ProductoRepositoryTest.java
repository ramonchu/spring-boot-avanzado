// Apartado 7.3.2: @DataJpaTest para repositorios
package com.ejemplo.producto;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

@DataJpaTest
class ProductoRepositoryTest {
    @Autowired ProductoRepository repo;
    @Autowired TestEntityManager em;
    @Test
    void should_findByPrecioMenorQue() {
        em.persistAndFlush(new Producto(
            null, "Raton", 25.0));
        em.persistAndFlush(new Producto(
            null, "Monitor", 350.0));
        var baratos = repo
            .findByPrecioLessThan(100.0);
        assertThat(baratos).hasSize(1)
            .extracting(Producto::getNombre)
            .containsExactly("Raton");
    }
}
