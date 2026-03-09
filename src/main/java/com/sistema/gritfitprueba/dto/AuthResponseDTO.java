package com.sistema.gritfitprueba.dto;

public record AuthResponseDTO(
        String token,
        UsuarioDTO usuario
) {
}
