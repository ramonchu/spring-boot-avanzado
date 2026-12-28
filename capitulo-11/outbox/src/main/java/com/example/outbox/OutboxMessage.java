// Apartado 11.7: El Outbox Pattern: atomicidad entre BD y mensajería
package com.example.outbox;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;
import lombok.Getter;
import lombok.Setter;

@Entity @Getter @Setter
@Table(name = "outbox_messages")
public class OutboxMessage {
    @Id @GeneratedValue
    private Long id;
    private String topic;
    private String messageKey;
    @Column(columnDefinition = "TEXT")
    private String payload;
    private Instant createdAt;
    private boolean published;
}
