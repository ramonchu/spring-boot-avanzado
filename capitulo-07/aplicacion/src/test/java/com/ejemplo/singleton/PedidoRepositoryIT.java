// Apartado 7.5.1: Testcontainers para dependencias externas
package com.ejemplo.singleton;

import static org.assertj.core.api.Assertions.assertThat;

import com.ejemplo.PedidoRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

// Clase de test que hereda la configuración
class PedidoRepositoryIT extends BasePostgresIT {
    @Autowired PedidoRepository repo;
    // tests...

    // Añadido
    @Test
    void arranca_con_el_contenedor_compartido() {
        assertThat(repo.count()).isNotNegative();
    }
}
