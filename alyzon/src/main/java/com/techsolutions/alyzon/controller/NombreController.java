package com.techsolutions.alyzon.controller;

import com.techsolutions.alyzon.dto.NombreCompletoDTO;
import com.techsolutions.alyzon.dto.NombreDTO;
import com.techsolutions.alyzon.entity.Nombre;
import com.techsolutions.alyzon.service.NombreService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RefreshScope
@RestController
@RequestMapping("/nombres")
@RequiredArgsConstructor
public class NombreController {

    private final NombreService service;

    @Value("${mensaje.bienvenida:Bienvenido al microservicio de nombres}")
    private String mensajeBienvenida;

    @GetMapping
    public List<Nombre> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Nombre> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<Nombre> create(@Valid @RequestBody NombreDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Nombre> update(@PathVariable Long id, @Valid @RequestBody NombreDTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/completo/{idNombre}/{idApellido}")
    public ResponseEntity<NombreCompletoDTO> getNombreCompleto(
            @PathVariable Long idNombre,
            @PathVariable Long idApellido) {
        return ResponseEntity.ok(service.getNombreCompleto(idNombre, idApellido));
    }

    @GetMapping("/bienvenida")
    public ResponseEntity<String> bienvenida() {
        return ResponseEntity.ok(mensajeBienvenida);
    }
}
