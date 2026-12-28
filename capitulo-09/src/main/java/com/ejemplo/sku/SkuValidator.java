// Apartado 9.8.2: Validaciones personalizadas
package com.ejemplo.sku;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.regex.Pattern;

public class SkuValidator implements
    ConstraintValidator<
        SkuValido, String> {

    private static final Pattern SKU =
        Pattern.compile("^[A-Z]{3}-\\d{4}$");

    @Override
    public boolean isValid(String val,
            ConstraintValidatorContext c) {
        if (val == null) return true;
        return SKU.matcher(val).matches();
    }
}
