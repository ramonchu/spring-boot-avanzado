# Capítulo 8. Observabilidad

| Apartado | Ficheros |
|---|---|
| 8.2.1 Endpoints de salud y métricas | [`application.yml`](src/main/resources/application.yml), [`CacheHealthIndicator.java`](src/main/java/com/ejemplo/CacheHealthIndicator.java) |
| 8.2.3 Los endpoints más útiles de Actuator | [`application.yml`](src/main/resources/application.yml) |
| 8.2.4 Personalización de endpoints | [`FeatureEndpoint.java`](src/main/java/com/ejemplo/FeatureEndpoint.java) |
| 8.3.1 Contadores, gauges y timers | [`OrderService.java`](src/main/java/com/ejemplo/OrderService.java) |
| 8.3.2 Registros de métricas y backends (Prometheus, Datadog) | [`prometheus.yml`](prometheus/prometheus.yml), [`application.yml`](src/main/resources/application.yml) |
| 8.4.1 Micrometer Tracing y Brave/OpenTelemetry | [`application.yml`](src/main/resources/application.yml) |
| 8.4.2 El muestreo de trazas: por qué no siempre al 100% | [`application.yml`](src/main/resources/application.yml) |
| 8.4.3 Propagación de contexto | [`PaymentService.java`](src/main/java/com/ejemplo/PaymentService.java) |
| 8.4.4 Correlación entre trazas y logs | [`logback-traza.xml`](src/main/resources/logback-traza.xml) |
| 8.5.1 Logback y configuración avanzada | [`logback-spring.xml`](src/main/resources/logback-spring.xml), [`PedidoController.java`](src/main/java/com/ejemplo/PedidoController.java) |
| 8.5.2 MDC y correlación de logs | [`MdcFilter.java`](src/main/java/com/ejemplo/MdcFilter.java) |
| 8.6.1 Grafana y Prometheus | [`latencia-p99.promql`](prometheus/latencia-p99.promql) |
| 8.6.2 Alertas efectivas: qué alertar y qué no | [`alertas.yml`](prometheus/alertas.yml) |

## Cómo se ejecuta

Las órdenes se dan desde la raíz del repositorio, salvo que se indique otra carpeta. Las pruebas del capítulo:

```bash
./mvnw -pl capitulo-08 test
```

```bash
./mvnw -pl capitulo-08 spring-boot:run
curl -X POST localhost:8080/api/pedidos \
  -H 'Content-Type: application/json' -d '{"clienteId":"CLI-1","total":50}'
curl localhost:8080/actuator/prometheus | grep pedidos
```

`prometheus/` contiene la configuración de Prometheus, las alertas y la consulta PromQL. No se envían trazas a ningún sitio si no hay un recolector escuchando; la aplicación funciona igual.
