# Capítulo 7. Testing con Spring Boot

| Apartado | Ficheros |
|---|---|
| 7.2.1 @SpringBootTest y el contexto de aplicación | [`PedidoIntegrationTest.java`](aplicacion/src/test/java/com/ejemplo/PedidoIntegrationTest.java) |
| 7.2.2 Configuración de test con @TestConfiguration | [`PedidoServiceTest.java`](aplicacion/src/test/java/com/ejemplo/PedidoServiceTest.java) |
| 7.3.1 @WebMvcTest para controladores | [`ProductoControllerTest.java`](aplicacion/src/test/java/com/ejemplo/producto/ProductoControllerTest.java) |
| 7.3.2 @DataJpaTest para repositorios | [`ProductoRepositoryTest.java`](aplicacion/src/test/java/com/ejemplo/producto/ProductoRepositoryTest.java) |
| 7.3.3 Preparación de datos con @Sql | [`sql/PedidoRepositoryIT.java`](aplicacion/src/test/java/com/ejemplo/sql/PedidoRepositoryIT.java) |
| 7.3.4 @RestClientTest para testear clientes HTTP | [`PagoGatewayClientTest.java`](aplicacion/src/test/java/com/ejemplo/pago/PagoGatewayClientTest.java) |
| 7.3.5 WireMock para simular APIs externas | [`FacturacionServiceIT.java`](aplicacion/src/test/java/com/ejemplo/factura/FacturacionServiceIT.java) |
| 7.4.1 @MockitoBean y @MockitoSpyBean | [`PagoControllerTest.java`](aplicacion/src/test/java/com/ejemplo/pago/PagoControllerTest.java) |
| 7.4.2 Mockito en profundidad | [`PedidoServiceUnitTest.java`](aplicacion/src/test/java/com/ejemplo/PedidoServiceUnitTest.java) |
| 7.5.1 Testcontainers para dependencias externas | [`contenedores/PedidoRepositoryIT.java`](aplicacion/src/test/java/com/ejemplo/contenedores/PedidoRepositoryIT.java), [`BasePostgresIT.java`](aplicacion/src/test/java/com/ejemplo/singleton/BasePostgresIT.java), [`singleton/PedidoRepositoryIT.java`](aplicacion/src/test/java/com/ejemplo/singleton/PedidoRepositoryIT.java) |
| 7.5.2 @DynamicPropertySource | [`RedisIT.java`](aplicacion/src/test/java/com/ejemplo/contenedores/RedisIT.java), [`KafkaIT.java`](aplicacion/src/test/java/com/ejemplo/contenedores/KafkaIT.java) |
| 7.6 Cobertura y métricas con JaCoCo | [`pom.xml`](aplicacion/pom.xml) |
| 7.7 Contract Testing con Spring Cloud Contract | [`obtener-producto.groovy`](servicio-productos/src/test/resources/contracts/obtener-producto.groovy), [`ProductoClientIT.java`](aplicacion/src/test/java/com/ejemplo/producto/ProductoClientIT.java) |
| 7.8.1 Organización y nomenclatura de tests | [`ProductoServiceTest.java`](servicio-productos/src/test/java/com/empresa/productos/ProductoServiceTest.java) |
| 7.8.2 Velocidad de la suite y paralelización | [`junit-platform.properties`](servicio-productos/src/test/resources/junit-platform.properties) |

## Cómo se ejecuta

Las órdenes se dan desde la raíz del repositorio, salvo que se indique otra carpeta. Las pruebas del capítulo, que necesitan Docker:

```bash
./mvnw -pl capitulo-07/aplicacion -am verify
```

Son dos módulos: `servicio-productos` es el productor del contrato y `aplicacion`, el consumidor y el resto del capítulo. `verify` ejecuta también las pruebas con Testcontainers (PostgreSQL, Redis y Kafka) y exige la cobertura mínima de JaCoCo; el informe queda en `capitulo-07/aplicacion/target/site/jacoco`. `ProductoClientIT` levanta los *stubs* en el puerto 8080, así que tiene que estar libre.
