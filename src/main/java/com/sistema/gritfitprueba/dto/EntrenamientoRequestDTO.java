package com.sistema.gritfitprueba.dto;

import com.sistema.gritfitprueba.model.Usuario;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

public record EntrenamientoRequestDTO(
        @Schema(example = "Rutina de Pierna", description = "Nombre del entrenamiento")
        String nombre,

        @Schema(example = "Enfoque en cuádriceps", description = "Breve descripción")
        String descripcion,

        @Schema(example = "60")
        Integer duracionMinutos
) {
}
