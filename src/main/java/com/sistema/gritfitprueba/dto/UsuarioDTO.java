package com.sistema.gritfitprueba.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UsuarioDTO(Long id,
                         @NotBlank(message = "El nombre no puede estar vacío")
                         String nombre,

                         String password,

                         @Email(message = "El formato del email no es válido")
                         @NotBlank(message = "El email es obligatorio")
                         String email) {
}
