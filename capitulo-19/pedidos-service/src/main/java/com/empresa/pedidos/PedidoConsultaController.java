// Añadido: la lectura que describe el contrato.
package com.empresa.pedidos;

import java.math.BigDecimal;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
public class PedidoConsultaController {

    public record PedidoDto(Long id, String estado, BigDecimal total, Long clienteId) {
    }

    private final PedidoRepository repo;

    @GetMapping("/{id}")
    ResponseEntity<PedidoDto> obtener(@PathVariable Long id) {
        return ResponseEntity.of(repo.findById(id).map(PedidoConsultaController::dto));
    }

    @GetMapping
    List<PedidoDto> listar(@RequestParam String estado) {
        return repo.findByEstado(estado).stream().map(PedidoConsultaController::dto).toList();
    }

    private static PedidoDto dto(Pedido p) {
        return new PedidoDto(p.getId(), p.getEstado(), p.getTotal(), p.getClienteId());
    }
}
