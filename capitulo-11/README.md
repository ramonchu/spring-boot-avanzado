# Capítulo 11. Mensajería y eventos

| Apartado | Ficheros |
|---|---|
| 11.2.1 Publicación y escucha de eventos | [`OrderCreatedEvent.java`](eventos/src/main/java/com/example/orders/OrderCreatedEvent.java), [`orders/OrderService.java`](eventos/src/main/java/com/example/orders/OrderService.java), [`NotificationListener.java`](eventos/src/main/java/com/example/orders/NotificationListener.java) |
| 11.2.2 Eventos transaccionales | [`AuditListener.java`](eventos/src/main/java/com/example/orders/AuditListener.java) |
| 11.3.1 Configuración de Spring AMQP | [`rabbitmq/application.yml`](rabbitmq/src/main/resources/application.yml), [`RabbitConfig.java`](rabbitmq/src/main/java/com/example/orders/RabbitConfig.java) |
| 11.3.2 Productor y consumidor | [`OrderProducer.java`](rabbitmq/src/main/java/com/example/orders/OrderProducer.java), [`OrderConsumer.java`](rabbitmq/src/main/java/com/example/orders/OrderConsumer.java), [`ManualOrderConsumer.java`](rabbitmq/src/main/java/com/example/ackmanual/ManualOrderConsumer.java) |
| 11.4.1 Configuración de Spring Kafka | [`kafka/application.yml`](kafka/src/main/resources/application.yml) |
| 11.4.3 Productor y consumidor con KafkaTemplate | [`KafkaOrderProducer.java`](kafka/src/main/java/com/example/orders/KafkaOrderProducer.java), [`KafkaOrderConsumer.java`](kafka/src/main/java/com/example/orders/KafkaOrderConsumer.java), [`ProductorConResultado.java`](kafka/src/main/java/com/example/orders/ProductorConResultado.java) |
| 11.5.1 JSON con Jackson | [`RabbitConfig.java`](rabbitmq/src/main/java/com/example/orders/RabbitConfig.java) |
| 11.5.2 Avro y Schema Registry | [`OrderEvent.avsc`](avro/src/main/avro/OrderEvent.avsc), [`avro/application.yml`](avro/src/main/resources/application.yml) |
| 11.6.3 Política de reintentos | [`PaymentService.java`](kafka/src/main/java/com/example/orders/pago/PaymentService.java), [`PaymentConJitterService.java`](kafka/src/main/java/com/example/orders/pago/PaymentConJitterService.java) |
| 11.6.4 Idempotencia en consumidores: por qué es necesaria | [`IdempotentOrderHandler.java`](kafka/src/main/java/com/example/orders/idempotencia/IdempotentOrderHandler.java) |
| 11.6.5 Dead Letter Queue | [`RabbitConfig.java`](rabbitmq/src/main/java/com/example/orders/RabbitConfig.java), [`KafkaConfig.java`](kafka/src/main/java/com/example/orders/KafkaConfig.java), [`DeadLetterConsumer.java`](rabbitmq/src/main/java/com/example/orders/DeadLetterConsumer.java) |
| 11.7 El Outbox Pattern: atomicidad entre BD y mensajería | [`SinOutboxService.java`](outbox/src/main/java/com/example/outbox/SinOutboxService.java), [`OutboxMessage.java`](outbox/src/main/java/com/example/outbox/OutboxMessage.java), [`outbox/OrderService.java`](outbox/src/main/java/com/example/outbox/OrderService.java), [`OutboxPoller.java`](outbox/src/main/java/com/example/outbox/OutboxPoller.java) |

## Cómo se ejecuta

Las órdenes se dan desde la raíz del repositorio, salvo que se indique otra carpeta. Las pruebas del capítulo, que necesitan Docker:

```bash
./mvnw -pl capitulo-11/eventos,capitulo-11/rabbitmq,capitulo-11/kafka,capitulo-11/avro,capitulo-11/outbox verify
```

Un módulo por herramienta: `eventos` (eventos de Spring), `rabbitmq`, `kafka`, `avro` y `outbox`. Las pruebas levantan RabbitMQ y Kafka con Testcontainers, y es la manera de ver funcionar el capítulo: las aplicaciones no tienen interfaz ni endpoints. Arrancadas a mano buscan los servidores en `localhost`, con los puertos de siempre (5672 y 9092). La prueba de `avro` usa el registro de esquemas en memoria de Confluent, `mock://`.
