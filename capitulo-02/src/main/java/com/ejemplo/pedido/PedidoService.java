// Añadido: el texto lo da por hecho
package com.ejemplo.pedido;

import org.springframework.stereotype.Service;

@Service
public class PedidoService {

    public Pedido crear(String referencia) {
        return new Pedido(referencia);
    }
}
