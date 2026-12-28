// Apartado 4.4.2: Specifications y Querydsl
package com.ejemplo;

import org.springframework.data.jpa.domain.Specification;

public class ClienteSpecs {
    public static Specification<Cliente>
            activo() {
        return (root, q, cb) ->
            cb.isTrue(root.get("activo"));
    }
    public static Specification<Cliente>
            emailComo(String frag) {
        return (root, q, cb) -> cb.like(
            root.get("email"),
            "%" + frag + "%");
    }
}
