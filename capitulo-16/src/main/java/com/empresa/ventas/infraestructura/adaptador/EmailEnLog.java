// Añadido: el texto lo da por hecho
package com.empresa.ventas.infraestructura.adaptador;

import com.empresa.ventas.aplicacion.EmailService;
import com.empresa.ventas.dominio.modelo.Money;
import com.empresa.ventas.dominio.modelo.PedidoId;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class EmailEnLog implements EmailService {

    @Override
    public void enviarConfirmacion(PedidoId pedidoId, Money total) {
        log.info("Correo: pedido {} confirmado, {} €", pedidoId.valor(), total.getImporte());
    }
}
