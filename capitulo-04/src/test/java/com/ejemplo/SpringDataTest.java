// Añadido: prueba de los apartados 4.2 a 4.10.
package com.ejemplo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import jakarta.persistence.EntityManagerFactory;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import org.hibernate.SessionFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.data.domain.PageRequest;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.security.authentication.TestingAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.transaction.support.TransactionTemplate;

@SpringBootTest
@ExtendWith(OutputCaptureExtension.class)
class SpringDataTest {

    @Autowired ClienteRepository clientes;
    @Autowired PedidoRepository pedidos;
    @Autowired ProductoRepository productos;
    @Autowired CuentaRepository cuentas;
    @Autowired AuditoriaRepository auditorias;
    @Autowired ClienteJdbcDao dao;
    @Autowired ClienteService clienteService;
    @Autowired ListadoClientes listado;
    @Autowired PedidoService pedidoService;
    @Autowired ProductoService productoService;
    @Autowired InformePedidos informe;
    @Autowired TransferenciaService transferencias;
    @Autowired AuditoriaService auditoria;
    @Autowired TransactionTemplate tx;
    @Autowired EntityManagerFactory emf;

    Pedido pedido;
    Producto teclado;

    @BeforeEach
    void datos() {
        SecurityContextHolder.getContext().setAuthentication(
            new TestingAuthenticationToken("operador", "x"));
        teclado = productos.save(new Producto("Teclado", "electronica", new BigDecimal("50")));
        for (String nombre : List.of("Ana", "Luis", "Marta")) {
            var c = clientes.save(new Cliente(nombre, "García", "dni-" + nombre,
                LocalDate.of(2026, 1, 1)));
            pedido = new Pedido(c, new BigDecimal("100"));
            pedido.agregarLinea(teclado, 2);
            pedido = pedidos.save(pedido);
        }
    }

    @AfterEach
    void limpiar() {
        SecurityContextHolder.clearContext();
        pedidos.deleteAll();
        clientes.deleteAll();
        productos.deleteAll();
        auditorias.deleteAll();
    }

    long consultas(Runnable r) {
        var st = emf.unwrap(SessionFactory.class).getStatistics();
        st.clear();
        r.run();
        return st.getPrepareStatementCount();
    }

    @Test
    void consultas_derivadas_jpql_y_specifications() {
        assertThat(dao.findByActivo(true)).hasSize(3);
        assertThat(clientes.findByEmailAndActivo("ana@ejemplo.com", true)).hasSize(1);
        assertThat(clientes.findByDni("dni-Luis")).isPresent();
        assertThat(clientes.countByActivoTrue()).isEqualTo(3);
        assertThat(clienteService.buscar("ana", PageRequest.of(0, 10))).hasSize(1);
        assertThat(clienteService.buscar(null, PageRequest.of(0, 10))).hasSize(3);
        assertThat(pedidos.buscarPorClienteYEstado(
            pedido.getCliente().getId(), EstadoPedido.PENDIENTE)).hasSize(1);
        assertThat(pedidos.pedidosSuperanMinimo(new BigDecimal("99"))).hasSize(3);
        assertThat(clientes.desactivarInactivos(LocalDate.of(2026, 6, 1))).isEqualTo(3);
        assertThat(clientes.countByActivoTrue()).isZero();
    }

    @Test
    void join_fetch_evita_el_n_mas_uno() {
        assertThat(consultas(informe::recorrerConNMasUno)).isEqualTo(1 + 3);
        assertThat(consultas(() -> pedidos.findByEstadoConCliente(EstadoPedido.PENDIENTE)
            .forEach(p -> p.getCliente().getNombre()))).isEqualTo(1);
        assertThat(consultas(() -> pedidos.findByIdConDetalle(pedido.getId()).orElseThrow()
            .getLineas().get(0).getProducto().getNombre())).isEqualTo(1);
    }

    @Test
    void la_version_detecta_la_actualizacion_simultanea() {
        assertThat(productoService.actualizarPrecio(teclado.getId(), BigDecimal.TEN)
            .getPrecio()).isEqualByComparingTo("10");
        // «teclado» conserva la versión anterior
        assertThatThrownBy(() -> productos.save(teclado))
            .isInstanceOf(ObjectOptimisticLockingFailureException.class);
    }

    @Test
    void proyecciones_y_paginas() {
        assertThat(clientes.findByActivoTrue()).extracting(ClienteResumen::getNombre)
            .contains("Ana");
        assertThat(clientes.findByNombre("Ana").get(0).getNombreCompleto())
            .isEqualTo("Ana García");
        assertThat(pedidos.resumenPorEstado(EstadoPedido.PENDIENTE)).hasSize(3)
            .first().extracting(PedidoResumen::clienteNombre).isEqualTo("Ana");
        assertThat(listado.primeraPagina()).isEqualTo("3 de 3, 1 páginas");
        assertThat(productoService.hayMasElectronica()).isFalse();
    }

    @Test
    void transacciones() {
        assertThat(pedidoService.confirmar(pedido.getId()).getEstado())
            .isEqualTo(EstadoPedido.CONFIRMADO);
        assertThat(pedidoService.obtenerProductos(pedido.getId())).containsExactly("Teclado");

        cuentas.save(new Cuenta(1L, BigDecimal.TEN));
        // La cuenta 99 no existe: el importe sale de la 1 y no llega a ninguna parte
        transferencias.transferir(1L, 99L, BigDecimal.TEN);
        assertThat(cuentas.findAll()).singleElement()
            .satisfies(c -> assertThat(c.getSaldo()).isZero());

        // REQUIRES_NEW: la auditoría queda aunque la transacción exterior se deshaga
        tx.executeWithoutResult(s -> {
            auditoria.registrarAuditoria("BORRAR", 1L);
            s.setRollbackOnly();
        });
        assertThat(auditorias.count()).isEqualTo(1);
    }

    @Test
    void auditoria_y_eventos_de_dominio(CapturedOutput salida) {
        var c = clientes.findByDni("dni-Ana").orElseThrow();
        assertThat(c.getCreadoPor()).isEqualTo("operador");
        assertThat(c.getCreadoEn()).isNotNull();

        var p = pedidos.findById(pedido.getId()).orElseThrow();
        p.confirmar();
        pedidos.save(p);
        assertThat(salida).contains("Pedido " + p.getId() + " confirmado");
    }
}
