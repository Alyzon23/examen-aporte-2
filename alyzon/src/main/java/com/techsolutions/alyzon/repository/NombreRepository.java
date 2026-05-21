package com.techsolutions.alyzon.repository;

import com.techsolutions.alyzon.entity.Nombre;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NombreRepository extends JpaRepository<Nombre, Long> {
}
