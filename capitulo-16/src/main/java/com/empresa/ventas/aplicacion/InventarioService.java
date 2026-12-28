// Añadido: el texto lo da por hecho
package com.empresa.ventas.aplicacion;

import com.empresa.ventas.dominio.modelo.PedidoId;

public interface InventarioService {

    void reservar(PedidoId pedidoId);
}
