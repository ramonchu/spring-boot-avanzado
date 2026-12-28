// Apartado 5.5.2: Validadores personalizados
package com.ejemplo.validacion;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy =
    NifValidator.class)
public @interface NifValido {
    String message()
        default "NIF no válido";
    Class<?>[] groups() default {};
    Class<? extends Payload>[]
        payload() default {};
}
