// Añadido: el texto lo da por hecho
package com.ejemplo.pedido;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.springframework.stereotype.Service;

@Service
public class PedidoService {

    private final List<Pedido> pedidos = new CopyOnWriteArrayList<>();

    public List<Pedido> listar(int pagina) {
        return pedidos.stream().skip(pagina * 20L).limit(20).toList();
    }

    public Pedido crear(CrearPedidoRequest dto) {
        var pedido = new Pedido(pedidos.size() + 1L, dto.clienteId());
        pedidos.add(pedido);
        return pedido;
    }
}
