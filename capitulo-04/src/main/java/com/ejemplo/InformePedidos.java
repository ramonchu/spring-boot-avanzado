// Apartado 4.5: El problema de las consultas N+1
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class InformePedidos {

    private final PedidoRepository pedidoRepo;

    public InformePedidos(PedidoRepository pedidoRepo) {
        this.pedidoRepo = pedidoRepo;
    }

    @Transactional(readOnly = true)
    public void recorrerConNMasUno() {
        // --- Del libro, 4.5
        // Código aparentemente inocente
        List<Pedido> pedidos =
            pedidoRepo.findAll(); // 1 query

        for (Pedido p : pedidos) {
            // N queries adicionales
            String nombre =
                p.getCliente().getNombre();
        }
        // --- Fin
    }
}
