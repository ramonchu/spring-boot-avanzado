// Añadido: el texto lo da por hecho
package com.empresa.pedidos;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class PedidoNoEncontrado extends RuntimeException {

    public PedidoNoEncontrado(Long id) {
        super("No existe el pedido " + id);
    }
}
