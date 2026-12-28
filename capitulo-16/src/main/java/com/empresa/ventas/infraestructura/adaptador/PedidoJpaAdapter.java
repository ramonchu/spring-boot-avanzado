// Apartado 16.5.2: Implementación con Spring Data JPA
package com.empresa.ventas.infraestructura.adaptador;

import com.empresa.ventas.dominio.modelo.ClienteId;
import com.empresa.ventas.dominio.modelo.Pedido;
import com.empresa.ventas.dominio.modelo.PedidoId;
import com.empresa.ventas.dominio.puerto.salida.PedidoRepository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PedidoJpaAdapter
        implements PedidoRepository {

    private final PedidoJpaRepository jpa;
    private final PedidoMapper mapper;

    @Override
    public Optional<Pedido> buscarPorId(
            PedidoId id) {
        return jpa
            .findById(id.valor())
            .map(mapper::toDomain);
    }

    @Override
    public List<Pedido>
            pendientesDeExpedicion() {
        return jpa
            .findByEstado("CONFIRMADO")
            .stream()
            .map(mapper::toDomain)
            .toList();
    }

    @Override
    public Pedido guardar(Pedido pedido) {
        PedidoEntity entity =
            mapper.toEntity(pedido);
        PedidoEntity saved = jpa.save(entity);
        return mapper.toDomain(saved);
    }

    // delCliente() y eliminar() siguen
    // el mismo patrón

    // Añadido: los dos métodos que el texto deja indicados
    @Override
    public List<Pedido> delCliente(ClienteId id) {
        return jpa.findByClienteRecientes(id.valor(), LocalDateTime.now().minusYears(1))
            .stream().map(mapper::toDomain).toList();
    }

    @Override
    public void eliminar(PedidoId id) {
        jpa.deleteById(id.valor());
    }
}
