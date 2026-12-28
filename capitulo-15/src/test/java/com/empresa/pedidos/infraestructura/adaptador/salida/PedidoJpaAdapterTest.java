// Apartado 15.5.3: Tests de integración con adaptadores
package com.empresa.pedidos.infraestructura.adaptador.salida;

import static org.assertj.core.api.Assertions.assertThat;

import com.empresa.pedidos.dominio.modelo.Estado;
import com.empresa.pedidos.dominio.modelo.Pedido;
import com.empresa.pedidos.dominio.modelo.PedidoTest;
import com.empresa.pedidos.infraestructura.persistencia.PedidoJpaRepository;
import com.empresa.pedidos.infraestructura.persistencia.PedidoMapper;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

@DataJpaTest
class PedidoJpaAdapterTest {

    @Autowired
    private PedidoJpaRepository jpaRepo;

    private PedidoJpaAdapter adapter;

    @BeforeEach
    void setUp() {
        adapter = new PedidoJpaAdapter(
            jpaRepo, new PedidoMapper());
    }

    @Test
    void guardar_y_recuperar_pedido() {
        Pedido nuevo = new Pedido(null, List.of(
            PedidoTest.lineaEjemplo()));
        nuevo.confirmar();

        Pedido guardado =
            adapter.guardar(nuevo);

        Optional<Pedido> recuperado =
            adapter.buscarPorId(
                guardado.getId());

        assertThat(recuperado).isPresent();
        assertThat(recuperado.get()
            .getEstado())
            .isEqualTo(Estado.CONFIRMADO);
    }
}
