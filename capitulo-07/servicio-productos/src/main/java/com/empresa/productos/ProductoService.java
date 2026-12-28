// Añadido: el texto lo da por hecho
package com.empresa.productos;

import org.springframework.stereotype.Service;

@Service
public class ProductoService {

    public Producto buscar(Long id) {
        return new Producto(id, "Teclado", 49.99);
    }

    public double calcularPrecio(Producto producto, String tipoCliente) {
        return "VIP".equals(tipoCliente) ? producto.getPrecio() * 0.9 : producto.getPrecio();
    }

    public void validarStock(Producto producto) {
        if (producto.getStock() == 0) {
            throw new SinStockException();
        }
    }
}
