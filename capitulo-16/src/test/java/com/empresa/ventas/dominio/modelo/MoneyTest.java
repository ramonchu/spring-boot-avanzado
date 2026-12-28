// Añadido: prueba del apartado 16.4.1.
package com.empresa.ventas.dominio.modelo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigDecimal;
import java.util.Currency;
import org.junit.jupiter.api.Test;

class MoneyTest {

    static Money euros(String importe) {
        return new Money(new BigDecimal(importe), Currency.getInstance("EUR"));
    }

    @Test
    void igualdad_por_valor() {
        assertThat(euros("10")).isEqualTo(euros("10.00")).hasSameHashCodeAs(euros("10.00"));
    }

    @Test
    void operaciones() {
        assertThat(euros("10").sumar(euros("5.50"))).isEqualTo(euros("15.50"));
        assertThat(euros("10").aplicarDescuento(Porcentaje.de(15))).isEqualTo(euros("8.50"));
        assertThatThrownBy(() -> euros("-1")).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> Porcentaje.de(101)).isInstanceOf(IllegalArgumentException.class);
    }
}
