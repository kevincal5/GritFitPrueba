package com.sistema.gritfitprueba.dto;

import java.time.LocalDateTime;

public record EntrenamientoResponseDTO(
        String uuid,
        String nombre,
        String descripcion,
        LocalDateTime fechaEntrenamiento,
        Integer duracionMinutos
) {
}
