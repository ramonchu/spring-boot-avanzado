// Añadido: el texto lo da por hecho
package com.empresa.ventas.aplicacion;

import com.empresa.ventas.dominio.modelo.Money;
import com.empresa.ventas.dominio.modelo.PedidoId;

public interface EmailService {

    void enviarConfirmacion(PedidoId pedidoId, Money total);
}
