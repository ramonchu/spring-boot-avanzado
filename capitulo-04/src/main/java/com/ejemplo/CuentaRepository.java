// Añadido: el texto lo da por hecho
package com.ejemplo;

import java.math.BigDecimal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface CuentaRepository extends JpaRepository<Cuenta, Long> {

    @Modifying
    @Query("UPDATE Cuenta c SET c.saldo = c.saldo - :importe WHERE c.id = :id")
    int descontar(@Param("id") Long id, @Param("importe") BigDecimal importe);

    @Modifying
    @Query("UPDATE Cuenta c SET c.saldo = c.saldo + :importe WHERE c.id = :id")
    int acreditar(@Param("id") Long id, @Param("importe") BigDecimal importe);
}
