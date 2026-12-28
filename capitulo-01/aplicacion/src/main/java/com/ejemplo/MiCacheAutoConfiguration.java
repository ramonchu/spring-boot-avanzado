// Añadido: la segunda clase que registra el fichero .imports: aplica CacheConfiguration.
package com.ejemplo;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Import;

@AutoConfiguration
@Import(CacheConfiguration.class)
public class MiCacheAutoConfiguration {
}
