package com.lab.apis.controller;

import com.lab.apis.model.Vehiculo;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/vehiculos")
public class VehiculoController {

    private final List<Vehiculo> vehiculos = new ArrayList<>();
    private final AtomicLong contador = new AtomicLong();

    public VehiculoController() {
        vehiculos.add(new Vehiculo(1L, "Toyota", "Corolla", 2022, 145000.00));
        vehiculos.add(new Vehiculo(2L, "Honda", "Civic", 2021, 138000.00));
        vehiculos.add(new Vehiculo(3L, "Mazda", "CX-5", 2023, 210000.00));
        vehiculos.add(new Vehiculo(4L, "Chevrolet", "Onix", 2020, 95000.00));
        vehiculos.add(new Vehiculo(5L, "Ford", "Ranger", 2022, 260000.00));
        contador.set(5);
    }

    @GetMapping
    public List<Vehiculo> obtenerTodos() {
        return vehiculos;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vehiculo> obtenerPorId(@PathVariable Long id) {
        Optional<Vehiculo> encontrado = buscarPorId(id);
        return encontrado
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Vehiculo> crear(@RequestBody Vehiculo nuevo) {
        nuevo.setId(contador.incrementAndGet());
        vehiculos.add(nuevo);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Vehiculo> actualizar(@PathVariable Long id, @RequestBody Vehiculo actualizado) {
        Optional<Vehiculo> encontrado = buscarPorId(id);
        if (encontrado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Vehiculo existente = encontrado.get();
        existente.setMarca(actualizado.getMarca());
        existente.setModelo(actualizado.getModelo());
        existente.setAnio(actualizado.getAnio());
        existente.setPrecio(actualizado.getPrecio());
        return ResponseEntity.ok(existente);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Vehiculo> actualizarParcial(@PathVariable Long id, @RequestBody Vehiculo cambios) {
        Optional<Vehiculo> encontrado = buscarPorId(id);
        if (encontrado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Vehiculo existente = encontrado.get();
        if (cambios.getMarca() != null) {
            existente.setMarca(cambios.getMarca());
        }
        if (cambios.getModelo() != null) {
            existente.setModelo(cambios.getModelo());
        }
        if (cambios.getAnio() != null) {
            existente.setAnio(cambios.getAnio());
        }
        if (cambios.getPrecio() != null) {
            existente.setPrecio(cambios.getPrecio());
        }
        return ResponseEntity.ok(existente);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        Optional<Vehiculo> encontrado = buscarPorId(id);
        if (encontrado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        vehiculos.remove(encontrado.get());
        return ResponseEntity.noContent().build();
    }

    private Optional<Vehiculo> buscarPorId(Long id) {
        return vehiculos.stream()
                .filter(item -> item.getId().equals(id))
                .findFirst();
    }

}
