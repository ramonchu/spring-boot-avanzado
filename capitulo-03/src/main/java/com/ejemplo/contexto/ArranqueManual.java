// Apartado 3.2.1: BeanFactory vs ApplicationContext
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo.contexto;

import com.ejemplo.pedido.PedidoService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class ArranqueManual {

    public static void main(String[] args) {
        // --- Del libro, 3.2.1
        ApplicationContext ctx =
            new AnnotationConfigApplicationContext(
                AppConfig.class);
        PedidoService svc =
            ctx.getBean(PedidoService.class);
        // --- Fin
        System.out.println(svc.confirmar(1L).getEstado());
    }
}
