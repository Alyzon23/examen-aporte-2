package com.techsolutions.egas.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApellidoDTO {

    @NotBlank(message = "El apellido no puede estar vacío")
    @Size(min = 2, max = 50, message = "El apellido debe tener entre 2 y 50 caracteres")
    private String apellido;

    @NotNull(message = "El salario no puede ser nulo")
    @Positive(message = "El salario debe ser positivo")
    private Float salario;

    @NotNull(message = "El campo activo no puede ser nulo")
    private Boolean activo;
}
