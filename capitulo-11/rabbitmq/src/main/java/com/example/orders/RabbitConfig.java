// Apartado 11.3.1: Configuración de Spring AMQP
// Apartado 11.5.1: JSON con Jackson
// Apartado 11.6.5: Dead Letter Queue
package com.example.orders;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.FanoutExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {
    static final String Q = "orders";
    static final String EX = "orders-ex";
    @Bean Queue queue() {
        return QueueBuilder.durable(Q)
            .withArgument("x-dead-letter-exchange",
                "orders-dlx").build();
    }
    @Bean TopicExchange exchange() {
        return new TopicExchange(EX);
    }
    @Bean Binding binding(Queue queue,
            TopicExchange exchange) {
        return BindingBuilder.bind(queue)
            .to(exchange).with("orders.#");
    }

    // --- Del libro, 11.5.1
    @Bean MessageConverter jsonConverter() {
        return new Jackson2JsonMessageConverter();
    }
    // --- Fin

    // --- Del libro, 11.6.5
    // RabbitMQ: exchange, cola y binding de DLQ
    @Bean FanoutExchange ordersDlx() {
        return new FanoutExchange("orders-dlx");
    }
    @Bean Queue ordersDlq() {
        return new Queue("orders.dlq", true);
    }
    @Bean Binding dlqBinding() {
        return BindingBuilder.bind(ordersDlq())
            .to(ordersDlx());
    }
    // --- Fin
}
