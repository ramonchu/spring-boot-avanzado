// Añadido: el texto lo da por hecho
package com.example.orders;

import com.example.orders.OrderEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.KafkaListener;

@SpringBootApplication
public class AvroApplication {

    private static final Logger log = LoggerFactory.getLogger(AvroApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(AvroApplication.class, args);
    }

    @KafkaListener(topics = "orders-avro")
    void recibir(OrderEvent e) {
        log.info("Orden {} de {}", e.getOrderId(), e.getCustomer());
    }
}
