// Añadido: el texto lo da por hecho
package com.ejemplo.contexto;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan({"com.ejemplo.pedido", "com.ejemplo.notificacion"})
public class AppConfig {
}
