package com.techsolutions.alyzon.service;

import com.techsolutions.alyzon.client.EgasClient;
import com.techsolutions.alyzon.dto.ApellidoResponseDTO;
import com.techsolutions.alyzon.dto.NombreCompletoDTO;
import com.techsolutions.alyzon.dto.NombreDTO;
import com.techsolutions.alyzon.entity.Nombre;
import com.techsolutions.alyzon.repository.NombreRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NombreService {

    private final NombreRepository repository;
    private final EgasClient egasClient;

    public List<Nombre> findAll() {
        return repository.findAll();
    }

    public Nombre findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nombre no encontrado con id: " + id));
    }

    public Nombre save(NombreDTO dto) {
        Nombre nombre = new Nombre(null, dto.getNombre(), dto.getEdad(), dto.getFechaNacimiento());
        return repository.save(nombre);
    }

    public Nombre update(Long id, NombreDTO dto) {
        Nombre existing = findById(id);
        existing.setNombre(dto.getNombre());
        existing.setEdad(dto.getEdad());
        existing.setFechaNacimiento(dto.getFechaNacimiento());
        return repository.save(existing);
    }

    public void delete(Long id) {
        findById(id);
        repository.deleteById(id);
    }

    public NombreCompletoDTO getNombreCompleto(Long idNombre, Long idApellido) {
        Nombre nombre = findById(idNombre);
        ApellidoResponseDTO apellido = egasClient.getApellidoById(idApellido);
        String nombreCompleto = nombre.getNombre() + " " + apellido.getApellido();
        return new NombreCompletoDTO(nombre.getNombre(), apellido.getApellido(), nombreCompleto);
    }
}
