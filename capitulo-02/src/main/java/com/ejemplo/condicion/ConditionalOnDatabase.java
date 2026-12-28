// Apartado 2.6.2: Creación de condiciones personalizadas
package com.ejemplo.condicion;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.springframework.context.annotation.Conditional;

@Target({ElementType.TYPE,
    ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Conditional(DbAvailableCondition.class)
public @interface ConditionalOnDatabase {
}
