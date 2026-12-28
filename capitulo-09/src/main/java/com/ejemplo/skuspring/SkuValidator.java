// Apartado 9.8.2: Validaciones personalizadas
package com.ejemplo.skuspring;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.regex.Pattern;
import org.springframework.stereotype.Component;

@Component
public class SkuValidator implements
    ConstraintValidator<SkuValido, String> {

    // Ejemplo: inyectar repositorio para
    // comprobar existencia
    // @Autowired
    // private ProductoRepository repo;

    private static final Pattern SKU =
        Pattern.compile("^[A-Z]{3}-\\d{4}$");

    @Override
    public boolean isValid(String val,
            ConstraintValidatorContext c) {
        if (val == null) return true;
        return SKU.matcher(val).matches();
    }
}
