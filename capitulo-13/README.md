# Capítulo 13. Caché y rendimiento

| Apartado | Ficheros |
|---|---|
| 13.2.1 @Cacheable, @CachePut y @CacheEvict | [`ProductService.java`](catalogo/src/main/java/com/ejemplo/catalogo/ProductService.java) |
| 13.2.3 Configuración del CacheManager | [`caffeine/CacheConfig.java`](catalogo/src/main/java/com/ejemplo/caffeine/CacheConfig.java) |
| 13.3.2 Caffeine como caché local | [`application.yml`](catalogo/src/main/resources/application.yml) |
| 13.3.3 Redis como caché distribuida | [`redis/CacheConfig.java`](catalogo/src/main/java/com/ejemplo/redis/CacheConfig.java) |
| 13.4.2 El efecto cache stampede y cómo mitigarlo | [`jitter/CacheConfig.java`](catalogo/src/main/java/com/ejemplo/jitter/CacheConfig.java) |
| 13.4.3 Invalidación basada en eventos | [`ProductWriter.java`](catalogo/src/main/java/com/ejemplo/eventos/ProductWriter.java), [`CacheInvalidListener.java`](catalogo/src/main/java/com/ejemplo/eventos/CacheInvalidListener.java), [`ProductoService.java`](catalogo/src/main/java/com/ejemplo/kafka/ProductoService.java), [`CacheInvalidationConsumer.java`](catalogo/src/main/java/com/ejemplo/kafka/CacheInvalidationConsumer.java) |
| 13.5.1 Fetch strategies y N+1 | [`OrderRepository.java`](catalogo/src/main/java/com/ejemplo/catalogo/OrderRepository.java) |
| 13.5.2 Proyecciones y consultas nativas | [`ProductSummary.java`](catalogo/src/main/java/com/ejemplo/catalogo/ProductSummary.java), [`ProductRepository.java`](catalogo/src/main/java/com/ejemplo/catalogo/ProductRepository.java), [`ProductSummaryRecord.java`](catalogo/src/main/java/com/ejemplo/catalogo/ProductSummaryRecord.java), [`ProductRecordRepository.java`](catalogo/src/main/java/com/ejemplo/catalogo/ProductRecordRepository.java) |
| 13.6.1 Configuración de HikariCP | [`application.yml`](catalogo/src/main/resources/application.yml) |
| 13.6.2 Monitorización del pool | [`alertas.yml`](catalogo/prometheus/alertas.yml) |
| 13.7.1 Compresión y cabeceras de caché | [`application.yml`](catalogo/src/main/resources/application.yml), [`catalogo/ProductController.java`](catalogo/src/main/java/com/ejemplo/catalogo/ProductController.java) |
| 13.7.2 Respuestas reactivas con WebFlux | [`reactivo/ProductController.java`](reactivo/src/main/java/com/ejemplo/reactivo/ProductController.java) |
| 13.8.1 Midiendo la efectividad de la caché | [`application.yml`](catalogo/src/main/resources/application.yml), [`BusinessMetrics.java`](catalogo/src/main/java/com/ejemplo/catalogo/BusinessMetrics.java), [`hit-rate.promql`](catalogo/prometheus/hit-rate.promql) |

## Cómo se ejecuta

Las órdenes se dan desde la raíz del repositorio, salvo que se indique otra carpeta. Las pruebas del capítulo, que necesitan Docker:

```bash
./mvnw -pl capitulo-13/catalogo,capitulo-13/reactivo verify
```

```bash
./mvnw -pl capitulo-13/catalogo spring-boot:run
curl -i localhost:8080/products/1
```

`catalogo` usa Caffeine y H2. Las variantes de la caché (Redis, dos niveles, *jitter*, invalidación por eventos) están en paquetes propios y las ejercitan las pruebas, las de Redis con Testcontainers. `reactivo` es el cliente WebFlux: escucha en el 8081 y pide los productos a `catalogo`.

El perfil de JFR del apartado 13.8.2 se graba con el `jar` de cualquier módulo:

```bash
java -XX:StartFlightRecording=duration=60s,filename=app.jfr \
  -jar capitulo-13/catalogo/target/catalogo-1.0.0.jar
```

## Lo que no está en un fichero

- 13.8.2 JFR y diagnóstico en producción: orden de terminal, arriba.
