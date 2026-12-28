// Apartado 5.5.2: Validadores personalizados
package com.ejemplo.validacion;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class NifValidator implements
      ConstraintValidator<NifValido,
                          String> {
    static final String L =
        "TRWAGMYFPDXBNJZSQVHLCKE";
    public boolean isValid(String v,
          ConstraintValidatorContext c) {
        if (v == null) return false;
        String s = v.toUpperCase();
        if (!s.matches(
                "[XYZ\\d]\\d{7}[A-Z]"))
            return false;
        // NIE: X, Y, Z valen 0, 1, 2
        String num = s.substring(0, 8)
            .replace('X', '0')
            .replace('Y', '1')
            .replace('Z', '2');
        int n = Integer.parseInt(num);
        return L.charAt(n % 23)
          == s.charAt(8);
    }
}
