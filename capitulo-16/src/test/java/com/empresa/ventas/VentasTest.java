// Añadido: prueba de los apartados 16.4 a 16.6.
package com.empresa.ventas;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.empresa.anemico.PedidoAnemicoRepository;
import com.empresa.anemico.PedidoService;
import com.empresa.inventario.aplicacion.StockService;
import com.empresa.ventas.aplicacion.PedidoApplicationService;
import com.empresa.ventas.dominio.modelo.CantidadInvalidaException;
import com.empresa.ventas.dominio.modelo.ClienteId;
import com.empresa.ventas.dominio.modelo.EstadoInvalidoException;
import com.empresa.ventas.dominio.modelo.Money;
import com.empresa.ventas.dominio.modelo.Pedido;
import com.empresa.ventas.dominio.modelo.PedidoId;
import com.empresa.ventas.dominio.modelo.PedidoVacioException;
import com.empresa.ventas.dominio.modelo.ProductoId;
import com.empresa.ventas.dominio.puerto.salida.PedidoRepository;
import java.math.BigDecimal;
import java.util.Currency;
import org.glassfish.jaxb.core.v2.model.core.ID;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.transaction.support.TransactionTemplate;

@SpringBootTest
@ExtendWith(OutputCaptureExtension.class)
class VentasTest {

    static final PedidoId ID = new PedidoId(1L);

    @Autowired
    PedidoRepository pedidos;
    @Autowired
    PedidoApplicationService servicio;
    @Autowired
    StockService stock;
    @Autowired
    TransactionTemplate tx;
    @Autowired
    PedidoAnemicoRepository anemicos;
    @Autowired
    PedidoService servicioAnemico;

    @Test
    void confirmar_avisa_y_reserva(CapturedOutput salida) {
        var pedido = new Pedido(ID, new ClienteId(7L));
        pedido.agregarLinea(new ProductoId(1L), 2, new Money(new BigDecimal("49.99"),
            Currency.getInstance("EUR")));
        tx.executeWithoutResult(e -> pedidos.guardar(pedido));

        servicio.confirmarPedido(ID);

        assertThat(salida).contains("Correo: pedido 1 confirmado, 99.98 €");
        assertThat(stock.disponible(1L)).isEqualTo(8);
        tx.executeWithoutResult(e -> {
            assertThat(pedidos.pendientesDeExpedicion()).hasSize(1);
            assertThat(pedidos.delCliente(new ClienteId(7L))).hasSize(1);
        });
        assertThatThrownBy(() -> servicio.confirmarPedido(ID))
            .isInstanceOf(EstadoInvalidoException.class);
    }

    @Test
    void las_invariantes_del_agregado() {
        var pedido = new Pedido(ID, new ClienteId(7L));
        assertThatThrownBy(pedido::confirmar).isInstanceOf(PedidoVacioException.class);
        assertThatThrownBy(() -> pedido.agregarLinea(new ProductoId(1L), 0, Money.ZERO))
            .isInstanceOf(CantidadInvalidaException.class);
    }

    @Test
    void el_modelo_anemico_se_puede_saltar_la_regla() {
        var pedido = new com.empresa.anemico.Pedido(1L, "BORRADOR", BigDecimal.TEN);
        anemicos.save(pedido);
        servicioAnemico.confirmar(1L);
        pedido.setEstado("cualquier cosa");
        assertThat(pedido.getEstado()).isEqualTo("cualquier cosa");
    }
}
