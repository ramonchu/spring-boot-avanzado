// Apartado 16.7.2: Dependencias entre módulos
package com.empresa.inventario.infraestructura;

import static org.springframework.transaction.annotation.Propagation.REQUIRES_NEW;
import static org.springframework.transaction.event.TransactionPhase.AFTER_COMMIT;

import com.empresa.integracion.PedidoConfirmadoEvent;
import com.empresa.inventario.aplicacion.StockService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionalEventListener;

// Módulo inventario escucha eventos
// publicados por el módulo ventas
// Sin importar clases de ventas
@Component
@RequiredArgsConstructor
public class StockListener {

    private final StockService stock;

    // El evento es un DTO compartido
    // en un paquete de integración,
    // no una clase del dominio de ventas
    @TransactionalEventListener(
        phase = AFTER_COMMIT)
    @Transactional(
        propagation = REQUIRES_NEW)
    public void onPedidoConfirmado(
            PedidoConfirmadoEvent event) {
        event.lineas().forEach(linea ->
            stock.reservar(
                linea.productoId(),
                linea.cantidad()));
    }
}
