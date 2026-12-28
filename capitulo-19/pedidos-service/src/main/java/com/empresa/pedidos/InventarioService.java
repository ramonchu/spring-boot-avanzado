// Añadido: sin servicio real: no hay más de 100 unidades de nada.
package com.empresa.pedidos;

import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class InventarioService {

    public String reservar(Long pedidoId, List<LineaPedido> lineas) {
        if (lineas.stream().anyMatch(l -> l.cantidad() > 100)) {
            throw new IllegalStateException("Sin stock");
        }
        return "reserva-" + pedidoId;
    }

    public void liberar(String reservaId) {
        log.info("Liberada {}", reservaId);
    }
}
