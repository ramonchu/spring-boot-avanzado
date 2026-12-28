// Añadido: el texto lo da por hecho
package com.empresa.acoplado;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoJpaRepository extends JpaRepository<PedidoEntity, Long> {
}
