package com.lab.apis.controller;

import com.lab.apis.model.Libro;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/libros")
public class LibroController {

    private final List<Libro> libros = new ArrayList<>();
    private final AtomicLong contador = new AtomicLong();

    public LibroController() {
        libros.add(new Libro(1L, "Cien anos de soledad", "Gabriel Garcia Marquez", "Novela", 180.00));
        libros.add(new Libro(2L, "1984", "George Orwell", "Ciencia ficcion", 150.00));
        libros.add(new Libro(3L, "El principito", "Antoine de Saint-Exupery", "Fabula", 90.00));
        libros.add(new Libro(4L, "Clean Code", "Robert C. Martin", "Tecnico", 320.00));
        libros.add(new Libro(5L, "Sapiens", "Yuval Noah Harari", "Ensayo", 260.00));
        contador.set(5);
    }

    @GetMapping
    public List<Libro> obtenerTodos() {
        return libros;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Libro> obtenerPorId(@PathVariable Long id) {
        Optional<Libro> encontrado = buscarPorId(id);
        return encontrado
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Libro> crear(@RequestBody Libro nuevo) {
        nuevo.setId(contador.incrementAndGet());
        libros.add(nuevo);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Libro> actualizar(@PathVariable Long id, @RequestBody Libro actualizado) {
        Optional<Libro> encontrado = buscarPorId(id);
        if (encontrado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Libro existente = encontrado.get();
        existente.setTitulo(actualizado.getTitulo());
        existente.setAutor(actualizado.getAutor());
        existente.setGenero(actualizado.getGenero());
        existente.setPrecio(actualizado.getPrecio());
        return ResponseEntity.ok(existente);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Libro> actualizarParcial(@PathVariable Long id, @RequestBody Libro cambios) {
        Optional<Libro> encontrado = buscarPorId(id);
        if (encontrado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Libro existente = encontrado.get();
        if (cambios.getTitulo() != null) {
            existente.setTitulo(cambios.getTitulo());
        }
        if (cambios.getAutor() != null) {
            existente.setAutor(cambios.getAutor());
        }
        if (cambios.getGenero() != null) {
            existente.setGenero(cambios.getGenero());
        }
        if (cambios.getPrecio() != null) {
            existente.setPrecio(cambios.getPrecio());
        }
        return ResponseEntity.ok(existente);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        Optional<Libro> encontrado = buscarPorId(id);
        if (encontrado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        libros.remove(encontrado.get());
        return ResponseEntity.noContent().build();
    }

    private Optional<Libro> buscarPorId(Long id) {
        return libros.stream()
                .filter(item -> item.getId().equals(id))
                .findFirst();
    }

}
