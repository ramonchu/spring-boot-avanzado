// Apartado 16.4.2: Antipatrón: el modelo anémico
package com.empresa.anemico;

import org.springframework.stereotype.Service;

// Toda la lógica en el servicio (también antipatrón)
@Service
public class PedidoService {
    public void confirmar(Long id) {
        Pedido p = repo.findById(id).orElseThrow();
        if (!p.getEstado().equals("BORRADOR")) {
            throw new IllegalStateException(
                "Solo se confirman pedidos en borrador");
        }
        p.setEstado("CONFIRMADO"); // manipulación directa
        repo.save(p);
    }

    // Añadido
    private final PedidoAnemicoRepository repo;

    public PedidoService(PedidoAnemicoRepository repo) {
        this.repo = repo;
    }
}
