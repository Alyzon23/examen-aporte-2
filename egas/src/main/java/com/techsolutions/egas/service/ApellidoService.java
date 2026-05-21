package com.techsolutions.egas.service;

import com.techsolutions.egas.dto.ApellidoDTO;
import com.techsolutions.egas.entity.Apellido;
import com.techsolutions.egas.repository.ApellidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ApellidoService {

    private final ApellidoRepository repository;

    public List<Apellido> findAll() {
        return repository.findAll();
    }

    public Apellido findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Apellido no encontrado con id: " + id));
    }

    public Apellido save(ApellidoDTO dto) {
        Apellido apellido = new Apellido(null, dto.getApellido(), dto.getSalario(), dto.getActivo());
        return repository.save(apellido);
    }

    public Apellido update(Long id, ApellidoDTO dto) {
        Apellido existing = findById(id);
        existing.setApellido(dto.getApellido());
        existing.setSalario(dto.getSalario());
        existing.setActivo(dto.getActivo());
        return repository.save(existing);
    }

    public void delete(Long id) {
        findById(id);
        repository.deleteById(id);
    }
}
