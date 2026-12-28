// Añadido: el texto lo da por hecho
package com.empresa.pedidos.infraestructura.persistencia;

import com.empresa.pedidos.dominio.modelo.LineaPedido;
import com.empresa.pedidos.dominio.modelo.Money;
import com.empresa.pedidos.dominio.modelo.Pedido;
import java.util.Currency;
import org.springframework.stereotype.Component;

@Component
public class PedidoMapper {

    public Pedido toDomain(PedidoEntity e) {
        return Pedido.reconstruir(e.getId(), e.getEstado(), e.getLineas().stream()
            .map(l -> new LineaPedido(l.producto(),
                new Money(l.precio(), Currency.getInstance(l.moneda())), l.cantidad()))
            .toList());
    }

    public PedidoEntity toEntity(Pedido p) {
        return new PedidoEntity(p.getId(), p.getEstado(), p.getLineas().stream()
            .map(l -> new PedidoEntity.LineaEmbeddable(l.producto(), l.precio().importe(),
                l.precio().moneda().getCurrencyCode(), l.cantidad()))
            .toList());
    }
}
