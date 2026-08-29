package com.lab.apis.controller;

import com.lab.apis.model.Empleado;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/empleados")
public class EmpleadoController {

    private final List<Empleado> empleados = new ArrayList<>();
    private final AtomicLong contador = new AtomicLong();

    public EmpleadoController() {
        empleados.add(new Empleado(1L, "Pedro Alvarez", "Desarrollador Backend", 8500.00, "Tecnologia"));
        empleados.add(new Empleado(2L, "Laura Mejia", "Analista de RRHH", 6200.00, "Recursos Humanos"));
        empleados.add(new Empleado(3L, "Jorge Castillo", "Contador", 7000.00, "Finanzas"));
        empleados.add(new Empleado(4L, "Sofia Herrera", "Disenadora UX", 7500.00, "Tecnologia"));
        empleados.add(new Empleado(5L, "Diego Morales", "Gerente de Ventas", 9500.00, "Ventas"));
        contador.set(5);
    }

    @GetMapping
    public List<Empleado> obtenerTodos() {
        return empleados;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Empleado> obtenerPorId(@PathVariable Long id) {
        Optional<Empleado> encontrado = buscarPorId(id);
        return encontrado
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Empleado> crear(@RequestBody Empleado nuevo) {
        nuevo.setId(contador.incrementAndGet());
        empleados.add(nuevo);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Empleado> actualizar(@PathVariable Long id, @RequestBody Empleado actualizado) {
        Optional<Empleado> encontrado = buscarPorId(id);
        if (encontrado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Empleado existente = encontrado.get();
        existente.setNombre(actualizado.getNombre());
        existente.setPuesto(actualizado.getPuesto());
        existente.setSalario(actualizado.getSalario());
        existente.setDepartamento(actualizado.getDepartamento());
        return ResponseEntity.ok(existente);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Empleado> actualizarParcial(@PathVariable Long id, @RequestBody Empleado cambios) {
        Optional<Empleado> encontrado = buscarPorId(id);
        if (encontrado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Empleado existente = encontrado.get();
        if (cambios.getNombre() != null) {
            existente.setNombre(cambios.getNombre());
        }
        if (cambios.getPuesto() != null) {
            existente.setPuesto(cambios.getPuesto());
        }
        if (cambios.getSalario() != null) {
            existente.setSalario(cambios.getSalario());
        }
        if (cambios.getDepartamento() != null) {
            existente.setDepartamento(cambios.getDepartamento());
        }
        return ResponseEntity.ok(existente);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        Optional<Empleado> encontrado = buscarPorId(id);
        if (encontrado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        empleados.remove(encontrado.get());
        return ResponseEntity.noContent().build();
    }

    private Optional<Empleado> buscarPorId(Long id) {
        return empleados.stream()
                .filter(item -> item.getId().equals(id))
                .findFirst();
    }

}
