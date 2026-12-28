// Apartado 3.3: El anti-patrón ServiceLocator
package com.ejemplo.antipatron;

import com.ejemplo.pedido.Pedido;
import com.ejemplo.pedido.PedidoRepository;

// Anti-patrón: Service Locator
public class PedidoService {

    public Pedido confirmar(Long id) {
        // Solicita la dependencia al locator
        PedidoRepository repo =
            ServiceLocator.get(
                PedidoRepository.class);
        return repo.findById(id)
            .orElseThrow();
    }
}
