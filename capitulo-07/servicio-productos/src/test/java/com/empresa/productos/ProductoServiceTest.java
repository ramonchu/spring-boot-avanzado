// Apartado 7.8.1: Organización y nomenclatura de tests
package com.empresa.productos;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class ProductoServiceTest {
    ProductoService service =
        new ProductoService();

    @Test
    void should_applyDiscount_when_vip() {
        var p = new Producto(
            1L, "Teclado", 100.0);
        var precio = service
            .calcularPrecio(p, "VIP");
        assertThat(precio).isEqualTo(90.0);
    }
    @Test
    void should_throw_when_noStock() {
        var p = new Producto(
            2L, "Monitor", 350.0);
        p.setStock(0);
        assertThatThrownBy(() ->
            service.validarStock(p)
        ).isInstanceOf(
            SinStockException.class);
    }
}
