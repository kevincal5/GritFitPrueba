package com.sistema.gritfitprueba.dto;

import com.sistema.gritfitprueba.model.Usuario;

import java.time.LocalDateTime;

public record EntrenamientoRequestDTO(
        String nombre,
        String descripcion,
        Integer duracionMinutos
) {
}
