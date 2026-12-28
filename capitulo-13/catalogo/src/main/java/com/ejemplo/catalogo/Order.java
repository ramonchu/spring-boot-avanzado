// Añadido: el texto lo da por hecho
package com.ejemplo.catalogo;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "orders")
@Getter
@NoArgsConstructor
public class Order {

    @Id @GeneratedValue
    private Long id;
    private String status;
    @ElementCollection
    private List<String> items = new ArrayList<>();

    public Order(String status, List<String> items) {
        this.status = status;
        this.items = items;
    }
}
