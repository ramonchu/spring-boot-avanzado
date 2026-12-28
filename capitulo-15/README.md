# Capítulo 15. Arquitectura hexagonal y puertos y adaptadores

| Apartado | Ficheros |
|---|---|
| 15.2.1 Dependencias directas al framework | [`PedidoService.java`](src/main/java/com/empresa/acoplado/PedidoService.java) |
| 15.2.2 Dificultades para testear | [`PedidoServiceTest.java`](src/test/java/com/empresa/acoplado/PedidoServiceTest.java) |
| 15.3.1 Puertos de entrada y de salida | [`ConfirmarPedidoUseCase.java`](src/main/java/com/empresa/pedidos/dominio/puerto/entrada/ConfirmarPedidoUseCase.java), [`PedidoRepository.java`](src/main/java/com/empresa/pedidos/dominio/puerto/salida/PedidoRepository.java), [`NotificacionService.java`](src/main/java/com/empresa/pedidos/dominio/puerto/salida/NotificacionService.java) |
| 15.3.2 Adaptadores primarios y secundarios | [`PedidoApplicationService.java`](src/main/java/com/empresa/pedidos/dominio/servicio/PedidoApplicationService.java) |
| 15.4.3 El dominio sin dependencias de Spring | [`Pedido.java`](src/main/java/com/empresa/pedidos/dominio/modelo/Pedido.java) |
| 15.4.4 Wiring con Spring | [`PedidoConfig.java`](src/main/java/com/empresa/pedidos/infraestructura/PedidoConfig.java), [`PedidoController.java`](src/main/java/com/empresa/pedidos/infraestructura/adaptador/entrada/PedidoController.java), [`PedidoJpaAdapter.java`](src/main/java/com/empresa/pedidos/infraestructura/adaptador/salida/PedidoJpaAdapter.java) |
| 15.5.2 Tests unitarios del dominio | [`PedidoTest.java`](src/test/java/com/empresa/pedidos/dominio/modelo/PedidoTest.java), [`PedidoApplicationServiceTest.java`](src/test/java/com/empresa/pedidos/dominio/servicio/PedidoApplicationServiceTest.java) |
| 15.5.3 Tests de integración con adaptadores | [`PedidoJpaAdapterTest.java`](src/test/java/com/empresa/pedidos/infraestructura/adaptador/salida/PedidoJpaAdapterTest.java), [`PedidoControllerTest.java`](src/test/java/com/empresa/pedidos/infraestructura/adaptador/entrada/PedidoControllerTest.java) |

## Cómo se ejecuta

Las órdenes se dan desde la raíz del repositorio, salvo que se indique otra carpeta. Las pruebas del capítulo:

```bash
./mvnw -pl capitulo-15 test
```

El núcleo (`dominio` y `aplicacion`) no depende de Spring; `ArquitecturaTest`, con ArchUnit, falla si alguien lo cambia. Las pruebas usan H2 y un servidor de correo simulado.

## Lo que no está en un fichero

- 15.1.3 Comparativa: arquitectura en capas, hexagonal y onion: esquema.
- 15.4.1 Estructura de paquetes: árbol de carpetas; el módulo lo sigue.
- 15.4.2 Organización de paquetes: por feature vs. por capa: árbol de carpetas.
- 15.6.3 Señales de sobreingeniería: lista en texto.
