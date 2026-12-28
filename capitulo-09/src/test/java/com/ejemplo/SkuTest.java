// Añadido: prueba del apartado 9.8.2.
package com.ejemplo;

import static org.assertj.core.api.Assertions.assertThat;

import jakarta.validation.Validation;
import org.junit.jupiter.api.Test;

class SkuTest {

    record Uno(@com.ejemplo.sku.SkuValido String sku) {
    }

    record Otro(@com.ejemplo.skuspring.SkuValido String sku) {
    }

    @Test
    void formato_del_sku() {
        try (var fabrica = Validation.buildDefaultValidatorFactory()) {
            var v = fabrica.getValidator();
            assertThat(v.validate(new Uno("ABC-1234"))).isEmpty();
            assertThat(v.validate(new Uno("abc-1"))).hasSize(1);
            assertThat(v.validate(new Otro("ABC-1234"))).isEmpty();
            assertThat(v.validate(new Otro("abc-1"))).hasSize(1);
        }
    }
}
