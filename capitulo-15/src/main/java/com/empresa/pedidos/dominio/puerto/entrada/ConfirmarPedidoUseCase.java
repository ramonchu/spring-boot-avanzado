// Apartado 15.3.1: Puertos de entrada y de salida
package com.empresa.pedidos.dominio.puerto.entrada;

// Puerto de entrada: caso de uso
public interface ConfirmarPedidoUseCase {
    void confirmar(Long pedidoId);
}
