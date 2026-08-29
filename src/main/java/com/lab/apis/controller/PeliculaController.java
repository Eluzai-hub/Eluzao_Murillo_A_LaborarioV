package com.lab.apis.controller;

import com.lab.apis.model.Pelicula;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/peliculas")
public class PeliculaController {

    private final List<Pelicula> peliculas = new ArrayList<>();
    private final AtomicLong contador = new AtomicLong();

    public PeliculaController() {
        peliculas.add(new Pelicula(1L, "El origen", "Christopher Nolan", "Ciencia ficcion", 2010));
        peliculas.add(new Pelicula(2L, "Coco", "Lee Unkrich", "Animacion", 2017));
        peliculas.add(new Pelicula(3L, "Parasite", "Bong Joon-ho", "Drama", 2019));
        peliculas.add(new Pelicula(4L, "El padrino", "Francis Ford Coppola", "Drama", 1972));
        peliculas.add(new Pelicula(5L, "Interestelar", "Christopher Nolan", "Ciencia ficcion", 2014));
        contador.set(5);
    }

    @GetMapping
    public List<Pelicula> obtenerTodos() {
        return peliculas;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pelicula> obtenerPorId(@PathVariable Long id) {
        Optional<Pelicula> encontrado = buscarPorId(id);
        return encontrado
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Pelicula> crear(@RequestBody Pelicula nuevo) {
        nuevo.setId(contador.incrementAndGet());
        peliculas.add(nuevo);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pelicula> actualizar(@PathVariable Long id, @RequestBody Pelicula actualizado) {
        Optional<Pelicula> encontrado = buscarPorId(id);
        if (encontrado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Pelicula existente = encontrado.get();
        existente.setTitulo(actualizado.getTitulo());
        existente.setDirector(actualizado.getDirector());
        existente.setGenero(actualizado.getGenero());
        existente.setAnio(actualizado.getAnio());
        return ResponseEntity.ok(existente);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Pelicula> actualizarParcial(@PathVariable Long id, @RequestBody Pelicula cambios) {
        Optional<Pelicula> encontrado = buscarPorId(id);
        if (encontrado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Pelicula existente = encontrado.get();
        if (cambios.getTitulo() != null) {
            existente.setTitulo(cambios.getTitulo());
        }
        if (cambios.getDirector() != null) {
            existente.setDirector(cambios.getDirector());
        }
        if (cambios.getGenero() != null) {
            existente.setGenero(cambios.getGenero());
        }
        if (cambios.getAnio() != null) {
            existente.setAnio(cambios.getAnio());
        }
        return ResponseEntity.ok(existente);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        Optional<Pelicula> encontrado = buscarPorId(id);
        if (encontrado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        peliculas.remove(encontrado.get());
        return ResponseEntity.noContent().build();
    }

    private Optional<Pelicula> buscarPorId(Long id) {
        return peliculas.stream()
                .filter(item -> item.getId().equals(id))
                .findFirst();
    }

}
