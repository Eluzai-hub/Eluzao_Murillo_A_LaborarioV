package com.lab.apis.controller;

import com.lab.apis.model.Tarea;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/tareas")
public class TareaController {

    private final List<Tarea> tareas = new ArrayList<>();
    private final AtomicLong contador = new AtomicLong();

    public TareaController() {
        tareas.add(new Tarea(1L, "Configurar proyecto Spring", "Crear estructura base del proyecto Maven", "Alta", true));
        tareas.add(new Tarea(2L, "Disenar modelos", "Definir clases de modelo para cada API", "Alta", true));
        tareas.add(new Tarea(3L, "Implementar controladores", "CRUD completo para las 10 APIs", "Alta", false));
        tareas.add(new Tarea(4L, "Crear coleccion Postman", "Organizar carpetas y requests por API", "Media", false));
        tareas.add(new Tarea(5L, "Redactar documento de evidencias", "Capturas de Postman y enlace al repositorio", "Media", false));
        contador.set(5);
    }

    @GetMapping
    public List<Tarea> obtenerTodos() {
        return tareas;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Tarea> obtenerPorId(@PathVariable Long id) {
        Optional<Tarea> encontrado = buscarPorId(id);
        return encontrado
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Tarea> crear(@RequestBody Tarea nuevo) {
        nuevo.setId(contador.incrementAndGet());
        tareas.add(nuevo);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Tarea> actualizar(@PathVariable Long id, @RequestBody Tarea actualizado) {
        Optional<Tarea> encontrado = buscarPorId(id);
        if (encontrado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Tarea existente = encontrado.get();
        existente.setTitulo(actualizado.getTitulo());
        existente.setDescripcion(actualizado.getDescripcion());
        existente.setPrioridad(actualizado.getPrioridad());
        existente.setCompletada(actualizado.getCompletada());
        return ResponseEntity.ok(existente);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Tarea> actualizarParcial(@PathVariable Long id, @RequestBody Tarea cambios) {
        Optional<Tarea> encontrado = buscarPorId(id);
        if (encontrado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Tarea existente = encontrado.get();
        if (cambios.getTitulo() != null) {
            existente.setTitulo(cambios.getTitulo());
        }
        if (cambios.getDescripcion() != null) {
            existente.setDescripcion(cambios.getDescripcion());
        }
        if (cambios.getPrioridad() != null) {
            existente.setPrioridad(cambios.getPrioridad());
        }
        if (cambios.getCompletada() != null) {
            existente.setCompletada(cambios.getCompletada());
        }
        return ResponseEntity.ok(existente);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        Optional<Tarea> encontrado = buscarPorId(id);
        if (encontrado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        tareas.remove(encontrado.get());
        return ResponseEntity.noContent().build();
    }

    private Optional<Tarea> buscarPorId(Long id) {
        return tareas.stream()
                .filter(item -> item.getId().equals(id))
                .findFirst();
    }

}
