# Capítulo 19. Comunicación entre servicios

| Apartado | Ficheros |
|---|---|
| 19.3.1 RestClient y WebClient | [`ClientesConfig.java`](consumidor/src/main/java/com/empresa/consumidor/ClientesConfig.java), [`PedidoClient.java`](consumidor/src/main/java/com/empresa/consumidor/PedidoClient.java) |
| 19.3.2 Timeouts: la configuración que más se omite y más importa | [`HttpClientConfig.java`](consumidor/src/main/java/com/empresa/apache/HttpClientConfig.java) |
| 19.3.3 Idempotencia en APIs: por qué el POST no siempre es idempotente | [`PagoController.java`](pagos-service/src/main/java/com/empresa/pagos/PagoController.java), [`PagoClient.java`](consumidor/src/main/java/com/empresa/consumidor/PagoClient.java) |
| 19.3.4 Declarative clients con @HttpExchange | [`InventarioHttpClient.java`](consumidor/src/main/java/com/empresa/consumidor/InventarioHttpClient.java), [`InventarioClientConfig.java`](consumidor/src/main/java/com/empresa/consumidor/InventarioClientConfig.java) |
| 19.4.1 Definición de servicios con Protocol Buffers | [`inventario.proto`](inventario-contrato/src/main/proto/inventario.proto) |
| 19.4.2 Integración con Spring Boot | [`inventario-service/pom.xml`](inventario-service/pom.xml), [`pedidos-service/pom.xml`](pedidos-service/pom.xml), [`InventarioGrpcService.java`](inventario-service/src/main/java/com/empresa/inventario/InventarioGrpcService.java), [`InventarioGrpcClient.java`](pedidos-service/src/main/java/com/empresa/pedidos/InventarioGrpcClient.java), [`pedidos-service/application.yml`](pedidos-service/src/main/resources/application.yml) |
| 19.5.1 Bindings y binders | [`pedidos-service/pom.xml`](pedidos-service/pom.xml), [`MensajeriaConfig.java`](pedidos-service/src/main/java/com/empresa/pedidos/MensajeriaConfig.java), [`pedidos-service/application.yml`](pedidos-service/src/main/resources/application.yml) |
| 19.5.2 Kafka y RabbitMQ como transportes | [`PedidoService.java`](pedidos-service/src/main/java/com/empresa/pedidos/PedidoService.java) |
| 19.6.1 Reintentos, timeouts y fallbacks | [`PedidoResilienceService.java`](consumidor/src/main/java/com/empresa/consumidor/PedidoResilienceService.java), [`consumidor/application.yml`](consumidor/src/main/resources/application.yml) |
| 19.6.2 Sagas y compensaciones | [`ConfirmarPedidoSaga.java`](pedidos-service/src/main/java/com/empresa/pedidos/ConfirmarPedidoSaga.java) |
| 19.7.1 Spring Cloud Contract | [`obtener-pedido.groovy`](pedidos-service/src/test/resources/contracts/pedidos/obtener-pedido.groovy), [`ContractVerifierBase.java`](pedidos-service/src/test/java/com/empresa/pedidos/ContractVerifierBase.java), [`PedidoClientTest.java`](consumidor/src/test/java/com/empresa/consumidor/PedidoClientTest.java) |
| 19.8 El patrón Strangler Fig para migrar de monolito a microservicios | [`migracion.yml`](gateway/migracion.yml) |
| 19.9 Service Mesh como capa de comunicación | [`inventario.yml`](istio/inventario.yml) |
| 19.10.2 Combinando patrones en la práctica | [`PedidoController.java`](pedidos-service/src/main/java/com/empresa/pedidos/PedidoController.java) |

## Cómo se ejecuta

Las órdenes se dan desde la raíz del repositorio, salvo que se indique otra carpeta. Las pruebas del capítulo, que necesitan Docker:

```bash
./mvnw -pl capitulo-19/inventario-contrato,capitulo-19/inventario-service,capitulo-19/pagos-service,capitulo-19/pedidos-service,capitulo-19/consumidor -am verify
```

| Módulo | Qué es | Puerto |
|---|---|---|
| `inventario-contrato` | El `.proto` y sus clases generadas | |
| `inventario-service` | Inventario por REST y gRPC | 8082 y 9090 |
| `pagos-service` | Pagos, para la saga | 8083 |
| `pedidos-service` | Cliente gRPC, saga, outbox y contrato | 8080 |
| `consumidor` | Feign, RestClient, balanceo y resiliencia | 8081 |

El libro no trae Compose para este capítulo; las pruebas de cada módulo sustituyen a los servicios vecinos. La de contratos del `consumidor` levanta los *stubs* de `pedidos-service` en el puerto 8080, que tiene que estar libre. La clase `PedidosTest` que el apartado 19.7.1 da abreviada no está escrita aquí: la genera el plugin en `pedidos-service/target/generated-test-sources`.

`gateway/migracion.yml` son rutas para el gateway del capítulo 18 e `istio/inventario.yml`, recursos de Istio que piden un clúster con la malla instalada.

## Lo que no está en un fichero

- 19.10.1 Matriz de decisión: lista en texto.
