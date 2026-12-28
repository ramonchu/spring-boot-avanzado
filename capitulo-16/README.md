# Capítulo 16. Domain-Driven Design con Spring

| Apartado | Ficheros |
|---|---|
| 16.2.1 Construyendo el vocabulario compartido | [`AlbaranTest.java`](src/test/java/com/empresa/logistica/dominio/AlbaranTest.java) |
| 16.3.3 Lenguaje ubicuo en la práctica | [`Albaran.java`](src/main/java/com/empresa/logistica/dominio/Albaran.java) |
| 16.4.1 Entidades y Value Objects | [`Money.java`](src/main/java/com/empresa/ventas/dominio/modelo/Money.java), [`Porcentaje.java`](src/main/java/com/empresa/ventas/dominio/modelo/Porcentaje.java) |
| 16.4.2 Antipatrón: el modelo anémico | [`anemico/Pedido.java`](src/main/java/com/empresa/anemico/Pedido.java), [`PedidoService.java`](src/main/java/com/empresa/anemico/PedidoService.java) |
| 16.4.3 Agregados y raíces de agregado | [`dominio/modelo/Pedido.java`](src/main/java/com/empresa/ventas/dominio/modelo/Pedido.java) |
| 16.5.1 Interfaz de repositorio en el dominio | [`PedidoRepository.java`](src/main/java/com/empresa/ventas/dominio/puerto/salida/PedidoRepository.java) |
| 16.5.2 Implementación con Spring Data JPA | [`PedidoJpaAdapter.java`](src/main/java/com/empresa/ventas/infraestructura/adaptador/PedidoJpaAdapter.java), [`PedidoJpaRepository.java`](src/main/java/com/empresa/ventas/infraestructura/adaptador/PedidoJpaRepository.java) |
| 16.6.1 Publicación con ApplicationEventPublisher | [`PedidoApplicationService.java`](src/main/java/com/empresa/ventas/aplicacion/PedidoApplicationService.java) |
| 16.6.2 Listeners y consistencia eventual | [`PedidoEventos.java`](src/main/java/com/empresa/ventas/aplicacion/PedidoEventos.java) |
| 16.7.2 Dependencias entre módulos | [`StockListener.java`](src/main/java/com/empresa/inventario/infraestructura/StockListener.java), [`ArchitectureTest.java`](src/test/java/com/empresa/ArchitectureTest.java) |

## Cómo se ejecuta

Las órdenes se dan desde la raíz del repositorio, salvo que se indique otra carpeta. Las pruebas del capítulo:

```bash
./mvnw -pl capitulo-16 test
```

El capítulo es de modelado y no arranca ningún servidor: las pruebas crean pedidos y albaranes, comprueban sus invariantes y siguen los eventos entre contextos.

## Lo que no está en un fichero

- 16.4.2 Antipatrón: el modelo anémico: extracto de la clase completa del apartado 16.4.1, que sí está.
- 16.7.1 Organización de paquetes por bounded context: árbol de carpetas; el módulo lo sigue.
- 16.8.1 Aplicaciones donde DDD es sobreingeniería: lista en texto.
