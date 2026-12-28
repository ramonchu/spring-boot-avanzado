# Capítulo 4. Spring Data y persistencia

| Apartado | Ficheros |
|---|---|
| 4.1 El problema del boilerplate JDBC/SQL | [`ClienteJdbcDao.java`](src/main/java/com/ejemplo/ClienteJdbcDao.java) |
| 4.3.1 CrudRepository, JpaRepository y PagingAndSortingRepository | [`ClienteRepository.java`](src/main/java/com/ejemplo/ClienteRepository.java) |
| 4.3.2 Consultas derivadas del nombre del método | [`ClienteRepository.java`](src/main/java/com/ejemplo/ClienteRepository.java) |
| 4.4.1 @Query con JPQL y SQL nativo | [`PedidoRepository.java`](src/main/java/com/ejemplo/PedidoRepository.java), [`ClienteRepository.java`](src/main/java/com/ejemplo/ClienteRepository.java) |
| 4.4.2 Specifications y Querydsl | [`ClienteSpecs.java`](src/main/java/com/ejemplo/ClienteSpecs.java), [`ClienteService.java`](src/main/java/com/ejemplo/ClienteService.java) |
| 4.5 El problema de las consultas N+1 | [`InformePedidos.java`](src/main/java/com/ejemplo/InformePedidos.java), [`PedidoRepository.java`](src/main/java/com/ejemplo/PedidoRepository.java) |
| 4.6 Optimistic locking con @Version | [`Producto.java`](src/main/java/com/ejemplo/Producto.java), [`ProductoService.java`](src/main/java/com/ejemplo/ProductoService.java) |
| 4.7.1 Proyecciones basadas en interfaz | [`ClienteRepository.java`](src/main/java/com/ejemplo/ClienteRepository.java), [`ClienteResumen.java`](src/main/java/com/ejemplo/ClienteResumen.java), [`ClienteCompleto.java`](src/main/java/com/ejemplo/ClienteCompleto.java) |
| 4.7.2 Proyecciones con clase DTO | [`PedidoResumen.java`](src/main/java/com/ejemplo/PedidoResumen.java), [`PedidoRepository.java`](src/main/java/com/ejemplo/PedidoRepository.java) |
| 4.8.1 @Transactional en detalle | [`PedidoService.java`](src/main/java/com/ejemplo/PedidoService.java) |
| 4.8.2 El contexto de persistencia y por qué @Transactional debe estar en el servicio | [`TransferenciaService.java`](src/main/java/com/ejemplo/TransferenciaService.java), [`PedidoService.java`](src/main/java/com/ejemplo/PedidoService.java) |
| 4.8.3 Propagación y aislamiento | [`AuditoriaService.java`](src/main/java/com/ejemplo/AuditoriaService.java) |
| 4.9 Paginación: Page frente a Slice | [`ClienteRepository.java`](src/main/java/com/ejemplo/ClienteRepository.java), [`ListadoClientes.java`](src/main/java/com/ejemplo/ListadoClientes.java), [`ProductoRepository.java`](src/main/java/com/ejemplo/ProductoRepository.java), [`ProductoService.java`](src/main/java/com/ejemplo/ProductoService.java) |
| 4.10.1 @CreatedDate, @LastModifiedBy | [`AuditoriaConfig.java`](src/main/java/com/ejemplo/AuditoriaConfig.java), [`Cliente.java`](src/main/java/com/ejemplo/Cliente.java), [`EntidadAuditable.java`](src/main/java/com/ejemplo/EntidadAuditable.java) |
| 4.10.2 Publicación de eventos de dominio | [`Pedido.java`](src/main/java/com/ejemplo/Pedido.java), [`NotificacionListener.java`](src/main/java/com/ejemplo/NotificacionListener.java) |

## Cómo se ejecuta

Las órdenes se dan desde la raíz del repositorio, salvo que se indique otra carpeta. Las pruebas del capítulo:

```bash
./mvnw -pl capitulo-04 test
```

Usa H2 en memoria. Las pruebas imprimen el SQL que genera Hibernate (`spring.jpa.show-sql=true`), que es donde se ve el problema N+1 del apartado 4.5 y sus soluciones.
