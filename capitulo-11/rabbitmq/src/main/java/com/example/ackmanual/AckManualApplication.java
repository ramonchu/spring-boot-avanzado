// Añadido: otra aplicación, porque su consumidor lee la misma cola que OrderConsumer.
package com.example.ackmanual;

import com.example.orders.DeadLetterConsumer;
import com.example.orders.OrderProducer;
import com.example.orders.RabbitConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Import;

@SpringBootApplication
@Import({RabbitConfig.class, OrderProducer.class, DeadLetterConsumer.class})
public class AckManualApplication {

    public static void main(String[] args) {
        SpringApplication.run(AckManualApplication.class, args);
    }
}
