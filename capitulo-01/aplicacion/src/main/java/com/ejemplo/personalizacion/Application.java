// Apartado 1.2.2: Personalización del arranque
package com.ejemplo.personalizacion;

import org.springframework.boot.Banner;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;

@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        new SpringApplicationBuilder(
                Application.class)
            .bannerMode(Banner.Mode.OFF)
            .profiles("produccion")
            .listeners(new MiListener())
            .run(args);
    }
}
