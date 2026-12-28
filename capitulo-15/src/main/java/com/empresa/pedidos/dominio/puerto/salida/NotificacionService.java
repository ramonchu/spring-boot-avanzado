// Apartado 15.3.1: Puertos de entrada y de salida
package com.empresa.pedidos.dominio.puerto.salida;

import com.empresa.pedidos.dominio.modelo.Pedido;

// Puerto de salida: notificación
public interface NotificacionService {
    void notificarConfirmacion(Pedido pedido);
}
