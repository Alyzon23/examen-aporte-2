package com.techsolutions.egas.controller;

import com.techsolutions.egas.dto.ApellidoDTO;
import com.techsolutions.egas.entity.Apellido;
import com.techsolutions.egas.service.ApellidoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/apellidos")
@RequiredArgsConstructor
public class ApellidoController {

    private final ApellidoService service;

    @GetMapping
    public List<Apellido> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Apellido> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<Apellido> create(@Valid @RequestBody ApellidoDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Apellido> update(@PathVariable Long id, @Valid @RequestBody ApellidoDTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
