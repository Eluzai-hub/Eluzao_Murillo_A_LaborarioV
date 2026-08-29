package com.lab.apis.controller;

import com.lab.apis.model.Pedido;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final List<Pedido> pedidos = new ArrayList<>();
    private final AtomicLong contador = new AtomicLong();

    public PedidoController() {
        pedidos.add(new Pedido(1L, "Marta Diaz", "Laptop Lenovo", 1, 4500.00, "PENDIENTE"));
        pedidos.add(new Pedido(2L, "Roberto Sanchez", "Mouse inalambrico", 2, 171.00, "ENVIADO"));
        pedidos.add(new Pedido(3L, "Elena Vasquez", "Silla de oficina", 1, 650.00, "ENTREGADO"));
        pedidos.add(new Pedido(4L, "Fernando Reyes", "Cafetera", 1, 220.00, "PENDIENTE"));
        pedidos.add(new Pedido(5L, "Patricia Lima", "Libreta A5", 5, 75.00, "ENVIADO"));
        contador.set(5);
    }

    @GetMapping
    public List<Pedido> obtenerTodos() {
        return pedidos;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pedido> obtenerPorId(@PathVariable Long id) {
        Optional<Pedido> encontrado = buscarPorId(id);
        return encontrado
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Pedido> crear(@RequestBody Pedido nuevo) {
        nuevo.setId(contador.incrementAndGet());
        pedidos.add(nuevo);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pedido> actualizar(@PathVariable Long id, @RequestBody Pedido actualizado) {
        Optional<Pedido> encontrado = buscarPorId(id);
        if (encontrado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Pedido existente = encontrado.get();
        existente.setCliente(actualizado.getCliente());
        existente.setProducto(actualizado.getProducto());
        existente.setCantidad(actualizado.getCantidad());
        existente.setTotal(actualizado.getTotal());
        existente.setEstado(actualizado.getEstado());
        return ResponseEntity.ok(existente);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Pedido> actualizarParcial(@PathVariable Long id, @RequestBody Pedido cambios) {
        Optional<Pedido> encontrado = buscarPorId(id);
        if (encontrado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Pedido existente = encontrado.get();
        if (cambios.getCliente() != null) {
            existente.setCliente(cambios.getCliente());
        }
        if (cambios.getProducto() != null) {
            existente.setProducto(cambios.getProducto());
        }
        if (cambios.getCantidad() != null) {
            existente.setCantidad(cambios.getCantidad());
        }
        if (cambios.getTotal() != null) {
            existente.setTotal(cambios.getTotal());
        }
        if (cambios.getEstado() != null) {
            existente.setEstado(cambios.getEstado());
        }
        return ResponseEntity.ok(existente);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        Optional<Pedido> encontrado = buscarPorId(id);
        if (encontrado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        pedidos.remove(encontrado.get());
        return ResponseEntity.noContent().build();
    }

    private Optional<Pedido> buscarPorId(Long id) {
        return pedidos.stream()
                .filter(item -> item.getId().equals(id))
                .findFirst();
    }

}
