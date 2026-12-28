// Apartado 15.4.4: Wiring con Spring
package com.empresa.pedidos.infraestructura.adaptador.salida;

import com.empresa.pedidos.dominio.modelo.Pedido;
import com.empresa.pedidos.dominio.puerto.salida.PedidoRepository;
import com.empresa.pedidos.infraestructura.persistencia.PedidoEntity;
import com.empresa.pedidos.infraestructura.persistencia.PedidoJpaRepository;
import com.empresa.pedidos.infraestructura.persistencia.PedidoMapper;
import java.util.Optional;
import org.springframework.stereotype.Component;

@Component
public class PedidoJpaAdapter
        implements PedidoRepository {

    private final PedidoJpaRepository jpa;
    private final PedidoMapper mapper;

    public PedidoJpaAdapter(
            PedidoJpaRepository jpa,
            PedidoMapper mapper) {
        this.jpa = jpa;
        this.mapper = mapper;
    }

    @Override
    public Optional<Pedido> buscarPorId(
            Long id) {
        return jpa.findById(id)
            .map(mapper::toDomain);
    }

    @Override
    public Pedido guardar(Pedido pedido) {
        PedidoEntity entity =
            mapper.toEntity(pedido);
        return mapper.toDomain(
            jpa.save(entity));
    }
}
