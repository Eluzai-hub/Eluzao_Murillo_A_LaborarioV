package com.lab.apis.controller;

import com.lab.apis.model.Estudiante;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/estudiantes")
public class EstudianteController {

    private final List<Estudiante> estudiantes = new ArrayList<>();
    private final AtomicLong contador = new AtomicLong();

    public EstudianteController() {
        estudiantes.add(new Estudiante(1L, "Axel", "Santizo", "Ingenieria en Sistemas", 21));
        estudiantes.add(new Estudiante(2L, "Maria", "Lopez", "Administracion de Empresas", 22));
        estudiantes.add(new Estudiante(3L, "Carlos", "Ramirez", "Ingenieria Industrial", 20));
        estudiantes.add(new Estudiante(4L, "Ana", "Gomez", "Diseno Grafico", 23));
        estudiantes.add(new Estudiante(5L, "Luis", "Perez", "Ingenieria en Sistemas", 19));
        contador.set(5);
    }

    @GetMapping
    public List<Estudiante> obtenerTodos() {
        return estudiantes;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Estudiante> obtenerPorId(@PathVariable Long id) {
        Optional<Estudiante> encontrado = buscarPorId(id);
        return encontrado
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Estudiante> crear(@RequestBody Estudiante nuevo) {
        nuevo.setId(contador.incrementAndGet());
        estudiantes.add(nuevo);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Estudiante> actualizar(@PathVariable Long id, @RequestBody Estudiante actualizado) {
        Optional<Estudiante> encontrado = buscarPorId(id);
        if (encontrado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Estudiante existente = encontrado.get();
        existente.setNombre(actualizado.getNombre());
        existente.setApellido(actualizado.getApellido());
        existente.setCarrera(actualizado.getCarrera());
        existente.setEdad(actualizado.getEdad());
        return ResponseEntity.ok(existente);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Estudiante> actualizarParcial(@PathVariable Long id, @RequestBody Estudiante cambios) {
        Optional<Estudiante> encontrado = buscarPorId(id);
        if (encontrado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Estudiante existente = encontrado.get();
        if (cambios.getNombre() != null) {
            existente.setNombre(cambios.getNombre());
        }
        if (cambios.getApellido() != null) {
            existente.setApellido(cambios.getApellido());
        }
        if (cambios.getCarrera() != null) {
            existente.setCarrera(cambios.getCarrera());
        }
        if (cambios.getEdad() != null) {
            existente.setEdad(cambios.getEdad());
        }
        return ResponseEntity.ok(existente);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        Optional<Estudiante> encontrado = buscarPorId(id);
        if (encontrado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        estudiantes.remove(encontrado.get());
        return ResponseEntity.noContent().build();
    }

    private Optional<Estudiante> buscarPorId(Long id) {
        return estudiantes.stream()
                .filter(item -> item.getId().equals(id))
                .findFirst();
    }

}
