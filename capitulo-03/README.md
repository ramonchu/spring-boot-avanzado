# Capítulo 3. Inyección de dependencias en profundidad

| Apartado | Ficheros |
|---|---|
| 3.1 El problema que resuelve la inversión de control | [`PedidoServiceTest.java`](src/test/java/com/ejemplo/pedido/PedidoServiceTest.java) |
| 3.2.1 BeanFactory vs ApplicationContext | [`ArranqueManual.java`](src/main/java/com/ejemplo/contexto/ArranqueManual.java) |
| 3.2.2 Registro y resolución de beans | [`RegistroConfig.java`](src/main/java/com/ejemplo/registro/RegistroConfig.java) |
| 3.3 El anti-patrón ServiceLocator | [`antipatron/PedidoService.java`](src/main/java/com/ejemplo/antipatron/PedidoService.java) |
| 3.4.1 Inyección por constructor | [`pedido/PedidoService.java`](src/main/java/com/ejemplo/pedido/PedidoService.java) |
| 3.4.2 Inyección por setter y por campo | [`InformeService.java`](src/main/java/com/ejemplo/informe/InformeService.java) |
| 3.6.1 Singleton, prototype y ámbitos web | [`RequestAudit.java`](src/main/java/com/ejemplo/ambito/RequestAudit.java) |
| 3.6.3 Ámbitos personalizados | [`TenantScope.java`](src/main/java/com/ejemplo/ambito/TenantScope.java), [`TenantScopeConfig.java`](src/main/java/com/ejemplo/ambito/TenantScopeConfig.java) |
| 3.7 Beans y concurrencia: qué es thread-safe en un singleton | [`ContadorService.java`](src/main/java/com/ejemplo/concurrencia/ContadorService.java) |
| 3.8.1 Callbacks de inicialización y destrucción | [`CacheCalentador.java`](src/main/java/com/ejemplo/ciclo/CacheCalentador.java) |
| 3.8.2 BeanPostProcessor y BeanFactoryPostProcessor | [`LogPostProcessor.java`](src/main/java/com/ejemplo/ciclo/LogPostProcessor.java) |
| 3.9.1 @Qualifier y @Primary | [`Notificador.java`](src/main/java/com/ejemplo/notificacion/Notificador.java), [`EmailNotificador.java`](src/main/java/com/ejemplo/notificacion/EmailNotificador.java), [`SmsNotificador.java`](src/main/java/com/ejemplo/notificacion/SmsNotificador.java), [`Sms.java`](src/main/java/com/ejemplo/notificacion/Sms.java) |
| 3.9.2 Inyección con genéricos y ObjectProvider | [`NotificacionService.java`](src/main/java/com/ejemplo/notificacion/NotificacionService.java) |

## Cómo se ejecuta

Las órdenes se dan desde la raíz del repositorio, salvo que se indique otra carpeta. Las pruebas del capítulo:

```bash
./mvnw -pl capitulo-03 test
```

`com.ejemplo.antipatron` reúne lo que el capítulo desaconseja y `com.ejemplo.concurrencia` el singleton con estado; están para compararlos con la versión buena.

## Lo que no está en un fichero

- 3.1 El problema que resuelve la inversión de control: antipatrón que no compila: DataSource es una interfaz.
- 3.5 Dependencias circulares y cómo resolverlas: salida de ejemplo.
- 3.8 Ciclo de vida completo de un bean: esquema.
