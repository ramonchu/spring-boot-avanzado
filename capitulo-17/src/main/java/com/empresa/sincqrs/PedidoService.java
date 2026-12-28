// Apartado 17.2.1: Motivación y beneficios
// El servicio de partida; no forma parte de la aplicación.
package com.empresa.sincqrs;

import com.empresa.pedidos.consultas.PedidoResumenDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

// Sin CQRS: el servicio mezcla lógica
// de escritura y consultas complejas
@Service
public class PedidoService {

    public void confirmarPedido(Long id) {
        // Lógica de dominio + invariantes
    }

    // Consulta que une 4 tablas para
    // una vista de listado
    public Page<PedidoResumenDto>
            listarParaPanel(Pageable p) {
        return repo.findPedidosConDetalle(p);
    }

    // Añadido
    interface PanelRepository {
        Page<PedidoResumenDto> findPedidosConDetalle(Pageable p);
    }

    private final PanelRepository repo;

    PedidoService(PanelRepository repo) {
        this.repo = repo;
    }
}
