// Añadido: el texto lo da por hecho
package com.empresa.pedidos.saga;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class PedidoService {

    public void cancelar(Long pedidoId, String motivo) {
        log.info("Pedido {} cancelado: {}", pedidoId, motivo);
    }
}
