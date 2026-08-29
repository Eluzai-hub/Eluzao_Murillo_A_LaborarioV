package com.lab.apis.controller;

import com.lab.apis.model.Curso;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/cursos")
public class CursoController {

    private final List<Curso> cursos = new ArrayList<>();
    private final AtomicLong contador = new AtomicLong();

    public CursoController() {
        cursos.add(new Curso(1L, "Programacion I", "Fundamentos de programacion en Java", 4, "Presencial"));
        cursos.add(new Curso(2L, "Base de Datos", "Modelado y consultas SQL", 3, "Virtual"));
        cursos.add(new Curso(3L, "Redes de Computadoras", "Fundamentos de redes y protocolos", 3, "Presencial"));
        cursos.add(new Curso(4L, "Ingenieria de Software", "Ciclo de vida y metodologias agiles", 4, "Hibrida"));
        cursos.add(new Curso(5L, "APIs REST con Spring", "Desarrollo de servicios web con Spring Boot", 3, "Virtual"));
        contador.set(5);
    }

    @GetMapping
    public List<Curso> obtenerTodos() {
        return cursos;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Curso> obtenerPorId(@PathVariable Long id) {
        Optional<Curso> encontrado = buscarPorId(id);
        return encontrado
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Curso> crear(@RequestBody Curso nuevo) {
        nuevo.setId(contador.incrementAndGet());
        cursos.add(nuevo);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Curso> actualizar(@PathVariable Long id, @RequestBody Curso actualizado) {
        Optional<Curso> encontrado = buscarPorId(id);
        if (encontrado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Curso existente = encontrado.get();
        existente.setNombre(actualizado.getNombre());
        existente.setDescripcion(actualizado.getDescripcion());
        existente.setCreditos(actualizado.getCreditos());
        existente.setModalidad(actualizado.getModalidad());
        return ResponseEntity.ok(existente);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Curso> actualizarParcial(@PathVariable Long id, @RequestBody Curso cambios) {
        Optional<Curso> encontrado = buscarPorId(id);
        if (encontrado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Curso existente = encontrado.get();
        if (cambios.getNombre() != null) {
            existente.setNombre(cambios.getNombre());
        }
        if (cambios.getDescripcion() != null) {
            existente.setDescripcion(cambios.getDescripcion());
        }
        if (cambios.getCreditos() != null) {
            existente.setCreditos(cambios.getCreditos());
        }
        if (cambios.getModalidad() != null) {
            existente.setModalidad(cambios.getModalidad());
        }
        return ResponseEntity.ok(existente);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        Optional<Curso> encontrado = buscarPorId(id);
        if (encontrado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        cursos.remove(encontrado.get());
        return ResponseEntity.noContent().build();
    }

    private Optional<Curso> buscarPorId(Long id) {
        return cursos.stream()
                .filter(item -> item.getId().equals(id))
                .findFirst();
    }

}
