package com.example.biblioteca.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AutorDTO {
    private Long id;

    @NotBlank(message = "El nombre no debe estar vacío")
    private String nombres;

    @NotBlank(message = "El apellido no debe estar vacío")
    private String apellidos;

    @NotBlank(message = "El pais no debe estar vacío")
    private String pais;

    @NotBlank(message = "El estado es obligatorio")
    @Pattern(regexp = "^[AI]$", message = "El estado debe ser 'A' o 'I'")
    private String estado;

}
