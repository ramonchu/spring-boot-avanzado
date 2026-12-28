// Añadido: el texto lo da por hecho
package com.ejemplo.productos;

import com.ejemplo.eventos.Evento;
import com.ejemplo.eventos.SseService;
import jakarta.validation.Valid;
import java.math.BigDecimal;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.springframework.http.HttpStatus;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final List<Producto> productos = new CopyOnWriteArrayList<>(
        List.of(new Producto("Teclado", new BigDecimal("49.99"))));
    private final SseService sse;
    private final SimpMessagingTemplate stomp;

    public ProductoController(SseService sse, SimpMessagingTemplate stomp) {
        this.sse = sse;
        this.stomp = stomp;
    }

    @GetMapping
    List<Producto> listar() {
        return productos;
    }

    // Avisa por SSE a quien lo crea y por STOMP a quien esté suscrito
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Producto crear(@Valid @RequestBody Producto producto, Authentication auth) {
        productos.add(producto);
        var evento = new Evento(productos.size(), "Producto creado: " + producto.nombre());
        sse.notificar(auth.getName(), evento);
        stomp.convertAndSend("/topic/productos", evento);
        return producto;
    }
}
