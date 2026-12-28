// Añadido: el modelo de escritura, aquí directamente como entidad.
package com.empresa.pedidos.comandos;

import com.empresa.pedidos.dominio.DomainEvent;
import com.empresa.pedidos.dominio.Estado;
import com.empresa.pedidos.dominio.EstadoInvalidoException;
import com.empresa.pedidos.dominio.Money;
import com.empresa.pedidos.dominio.PedidoConfirmado;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "pedidos")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Pedido {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long clienteId;
    @Enumerated(EnumType.STRING)
    private Estado estado = Estado.BORRADOR;
    private BigDecimal total = BigDecimal.ZERO;
    @Transient
    private final List<DomainEvent> eventos = new ArrayList<>();

    public static Pedido nuevo(Long clienteId) {
        var pedido = new Pedido();
        pedido.clienteId = clienteId;
        return pedido;
    }

    public void confirmar() {
        if (estado != Estado.BORRADOR) {
            throw new EstadoInvalidoException(id, estado);
        }
        estado = Estado.CONFIRMADO;
        eventos.add(new PedidoConfirmado(id, Money.euros(total), LocalDateTime.now()));
    }

    public List<DomainEvent> pullEvents() {
        var copia = List.copyOf(eventos);
        eventos.clear();
        return copia;
    }
}
