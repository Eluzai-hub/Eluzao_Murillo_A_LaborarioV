package com.lab.apis.controller;

import com.lab.apis.model.Cliente;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private final List<Cliente> clientes = new ArrayList<>();
    private final AtomicLong contador = new AtomicLong();

    public ClienteController() {
        clientes.add(new Cliente(1L, "Marta", "Diaz", "marta.diaz@example.com", "5555-1234"));
        clientes.add(new Cliente(2L, "Roberto", "Sanchez", "roberto.sanchez@example.com", "5555-5678"));
        clientes.add(new Cliente(3L, "Elena", "Vasquez", "elena.vasquez@example.com", "5555-9012"));
        clientes.add(new Cliente(4L, "Fernando", "Reyes", "fernando.reyes@example.com", "5555-3456"));
        clientes.add(new Cliente(5L, "Patricia", "Lima", "patricia.lima@example.com", "5555-7890"));
        contador.set(5);
    }

    @GetMapping
    public List<Cliente> obtenerTodos() {
        return clientes;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cliente> obtenerPorId(@PathVariable Long id) {
        Optional<Cliente> encontrado = buscarPorId(id);
        return encontrado
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Cliente> crear(@RequestBody Cliente nuevo) {
        nuevo.setId(contador.incrementAndGet());
        clientes.add(nuevo);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cliente> actualizar(@PathVariable Long id, @RequestBody Cliente actualizado) {
        Optional<Cliente> encontrado = buscarPorId(id);
        if (encontrado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Cliente existente = encontrado.get();
        existente.setNombre(actualizado.getNombre());
        existente.setApellido(actualizado.getApellido());
        existente.setCorreo(actualizado.getCorreo());
        existente.setTelefono(actualizado.getTelefono());
        return ResponseEntity.ok(existente);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Cliente> actualizarParcial(@PathVariable Long id, @RequestBody Cliente cambios) {
        Optional<Cliente> encontrado = buscarPorId(id);
        if (encontrado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Cliente existente = encontrado.get();
        if (cambios.getNombre() != null) {
            existente.setNombre(cambios.getNombre());
        }
        if (cambios.getApellido() != null) {
            existente.setApellido(cambios.getApellido());
        }
        if (cambios.getCorreo() != null) {
            existente.setCorreo(cambios.getCorreo());
        }
        if (cambios.getTelefono() != null) {
            existente.setTelefono(cambios.getTelefono());
        }
        return ResponseEntity.ok(existente);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        Optional<Cliente> encontrado = buscarPorId(id);
        if (encontrado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        clientes.remove(encontrado.get());
        return ResponseEntity.noContent().build();
    }

    private Optional<Cliente> buscarPorId(Long id) {
        return clientes.stream()
                .filter(item -> item.getId().equals(id))
                .findFirst();
    }

}
