// Apartado 4.10.1: @CreatedDate, @LastModifiedBy
package com.ejemplo;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import java.time.Instant;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@MappedSuperclass
@EntityListeners(
    AuditingEntityListener.class)
public abstract class EntidadAuditable {

    @CreatedDate
    @Column(updatable = false)
    private Instant creadoEn;

    @LastModifiedDate
    private Instant modificadoEn;

    @CreatedBy
    @Column(updatable = false)
    private String creadoPor;

    @LastModifiedBy
    private String modificadoPor;
}
