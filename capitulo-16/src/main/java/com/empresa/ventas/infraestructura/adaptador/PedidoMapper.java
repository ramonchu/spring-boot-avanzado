// Añadido: el texto lo da por hecho
package com.empresa.ventas.infraestructura.adaptador;

import com.empresa.ventas.dominio.modelo.ClienteId;
import com.empresa.ventas.dominio.modelo.Estado;
import com.empresa.ventas.dominio.modelo.LineaPedido;
import com.empresa.ventas.dominio.modelo.Money;
import com.empresa.ventas.dominio.modelo.Pedido;
import com.empresa.ventas.dominio.modelo.PedidoId;
import com.empresa.ventas.dominio.modelo.ProductoId;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Currency;
import org.springframework.stereotype.Component;

@Component
public class PedidoMapper {

    public Pedido toDomain(PedidoEntity e) {
        return Pedido.reconstruir(new PedidoId(e.getId()), new ClienteId(e.getClienteId()),
            Estado.valueOf(e.getEstado()), e.getLineas().stream()
                .map(l -> new LineaPedido(new ProductoId(l.productoId()), l.cantidad(),
                    new Money(l.precio(), Currency.getInstance(l.moneda()))))
                .toList());
    }

    public PedidoEntity toEntity(Pedido p) {
        return new PedidoEntity(p.getId().valor(), p.getClienteId().valor(),
            p.getEstado().name(), LocalDateTime.now(), new ArrayList<>(p.getLineas().stream()
                .map(l -> new PedidoEntity.Linea(l.productoId().valor(), l.cantidad(),
                    l.precioUnitario().getImporte(),
                    l.precioUnitario().getMoneda().getCurrencyCode()))
                .toList()));
    }
}
