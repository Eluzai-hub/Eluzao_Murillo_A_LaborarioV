package com.lab.apis.controller;

import com.lab.apis.model.Producto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final List<Producto> productos = new ArrayList<>();
    private final AtomicLong contador = new AtomicLong();

    public ProductoController() {
        productos.add(new Producto(1L, "Laptop Lenovo", 4500.00, "Tecnologia"));
        productos.add(new Producto(2L, "Mouse inalambrico", 85.50, "Tecnologia"));
        productos.add(new Producto(3L, "Silla de oficina", 650.00, "Muebles"));
        productos.add(new Producto(4L, "Cafetera", 220.00, "Electrodomesticos"));
        productos.add(new Producto(5L, "Libreta A5", 15.00, "Papeleria"));
        contador.set(5);
    }

    @GetMapping
    public List<Producto> obtenerTodos() {
        return productos;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Producto> obtenerPorId(@PathVariable Long id) {
        Optional<Producto> encontrado = buscarPorId(id);
        return encontrado
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Producto> crear(@RequestBody Producto nuevo) {
        nuevo.setId(contador.incrementAndGet());
        productos.add(nuevo);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Producto> actualizar(@PathVariable Long id, @RequestBody Producto actualizado) {
        Optional<Producto> encontrado = buscarPorId(id);
        if (encontrado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Producto existente = encontrado.get();
        existente.setNombre(actualizado.getNombre());
        existente.setPrecio(actualizado.getPrecio());
        existente.setCategoria(actualizado.getCategoria());
        return ResponseEntity.ok(existente);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Producto> actualizarParcial(@PathVariable Long id, @RequestBody Producto cambios) {
        Optional<Producto> encontrado = buscarPorId(id);
        if (encontrado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Producto existente = encontrado.get();
        if (cambios.getNombre() != null) {
            existente.setNombre(cambios.getNombre());
        }
        if (cambios.getPrecio() != null) {
            existente.setPrecio(cambios.getPrecio());
        }
        if (cambios.getCategoria() != null) {
            existente.setCategoria(cambios.getCategoria());
        }
        return ResponseEntity.ok(existente);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        Optional<Producto> encontrado = buscarPorId(id);
        if (encontrado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        productos.remove(encontrado.get());
        return ResponseEntity.noContent().build();
    }

    private Optional<Producto> buscarPorId(Long id) {
        return productos.stream()
                .filter(item -> item.getId().equals(id))
                .findFirst();
    }

}
