# Capítulo 17. CQRS y Event Sourcing

| Apartado | Ficheros |
|---|---|
| 17.2.1 Motivación y beneficios | [`PedidoService.java`](src/main/java/com/empresa/sincqrs/PedidoService.java) |
| 17.2.2 Modelos independientes | [`ConfirmarPedidoCommand.java`](src/main/java/com/empresa/pedidos/comandos/ConfirmarPedidoCommand.java), [`ListarPedidosQuery.java`](src/main/java/com/empresa/pedidos/consultas/ListarPedidosQuery.java) |
| 17.3.1 Modelo de comandos | [`PedidoCommandHandler.java`](src/main/java/com/empresa/pedidos/comandos/PedidoCommandHandler.java) |
| 17.3.2 Modelo de consultas y proyecciones | [`PedidoQueryHandler.java`](src/main/java/com/empresa/pedidos/consultas/PedidoQueryHandler.java), [`PedidoResumen.java`](src/main/java/com/empresa/pedidos/consultas/PedidoResumen.java), [`PedidoResumenRepository.java`](src/main/java/com/empresa/pedidos/consultas/PedidoResumenRepository.java) |
| 17.4.4 Event Store con Spring Data | [`EventoStoreEntry.java`](src/main/java/com/empresa/pedidos/eventsourcing/EventoStoreEntry.java), [`EventoStoreRepository.java`](src/main/java/com/empresa/pedidos/eventsourcing/EventoStoreRepository.java), [`EventStore.java`](src/main/java/com/empresa/pedidos/eventsourcing/EventStore.java) |
| 17.4.5 Reconstrucción de estado | [`PedidoEventSourced.java`](src/main/java/com/empresa/pedidos/eventsourcing/PedidoEventSourced.java) |
| 17.5.1 Flujo completo de un comando | [`PedidoCommandHandlerES.java`](src/main/java/com/empresa/pedidos/eventsourcing/PedidoCommandHandlerES.java) |
| 17.5.2 Proyecciones reactivas | [`PedidoResumenProyector.java`](src/main/java/com/empresa/pedidos/consultas/PedidoResumenProyector.java) |
| 17.6.1 Consistencia eventual en la práctica | [`PedidoController.java`](src/main/java/com/empresa/pedidos/api/PedidoController.java) |
| 17.6.2 El Saga pattern para transacciones distribuidas | [`PedidoConfirmacionSaga.java`](src/main/java/com/empresa/pedidos/saga/PedidoConfirmacionSaga.java) |
| 17.6.3 Estrategias de snapshot | [`SnapshotService.java`](src/main/java/com/empresa/pedidos/eventsourcing/SnapshotService.java), [`PedidoCargador.java`](src/main/java/com/empresa/pedidos/eventsourcing/PedidoCargador.java) |

## Cómo se ejecuta

Las órdenes se dan desde la raíz del repositorio, salvo que se indique otra carpeta. Las pruebas del capítulo, que necesitan Docker:

```bash
./mvnw -pl capitulo-17 verify
```

Usa PostgreSQL porque la tabla de eventos guarda `jsonb`. Las pruebas lo levantan con Testcontainers; para arrancar la aplicación:

```bash
docker run --rm -d --name pedidos-db -p 5432:5432 \
  -e POSTGRES_USER=pedidos -e POSTGRES_PASSWORD=pedidos \
  -e POSTGRES_DB=pedidos postgres:16-alpine
./mvnw -pl capitulo-17 spring-boot:run
```

## Lo que no está en un fichero

- 17.1.2 El modelo mental de CQRS: dos modelos, dos responsabilidades: lista en texto.
- 17.7.1 Señales de que CQRS aporta valor: lista en texto.
