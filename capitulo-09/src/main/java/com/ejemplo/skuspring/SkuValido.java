// Apartado 9.8.2: Validaciones personalizadas
// La misma anotación, aquí con el validador que gestiona Spring.
package com.ejemplo.skuspring;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(
    validatedBy = SkuValidator.class)
public @interface SkuValido {
    String message()
        default "SKU inválido";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
