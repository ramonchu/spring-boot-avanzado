// Añadido: el test del contrato no necesita Kafka; PedidosIT lo desactiva y usa uno de verdad.
package com.empresa.pedidos;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.cloud.stream.binder.test.TestChannelBinderConfiguration;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Configuration
@ConditionalOnProperty(name = "prueba.con-kafka", havingValue = "false", matchIfMissing = true)
@Import(TestChannelBinderConfiguration.class)
class SinKafka {
}
