package com.techsolutions.alyzon.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApellidoResponseDTO {
    private Long id;
    private String apellido;
    private Float salario;
    private Boolean activo;
}
