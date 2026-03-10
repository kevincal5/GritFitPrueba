package com.sistema.gritfitprueba.mapper;

import com.sistema.gritfitprueba.dto.EntrenamientoRequestDTO;
import com.sistema.gritfitprueba.dto.EntrenamientoResponseDTO;
import com.sistema.gritfitprueba.model.Entrenamiento;
import com.sistema.gritfitprueba.model.Usuario;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class EntrenamientoMapper {
    public Entrenamiento toEntity(EntrenamientoRequestDTO request, Usuario usuario) {
        if(request == null) return null;

        Entrenamiento entrenamiento = new Entrenamiento();
        entrenamiento.setNombre(request.nombre());
        entrenamiento.setDescripcion(request.descripcion());
        entrenamiento.setDuracionMinutos(request.duracionMinutos());
        entrenamiento.setFechaEntrenamiento(LocalDateTime.now());
        entrenamiento.setUsuario(usuario);

        return entrenamiento;
    }

    public EntrenamientoResponseDTO toResponse(Entrenamiento entrenamiento) {
        if(entrenamiento == null) return null;

        return new EntrenamientoResponseDTO(
                entrenamiento.getUuid().toString(),
                entrenamiento.getNombre(),
                entrenamiento.getDescripcion(),
                entrenamiento.getFechaEntrenamiento(),
                entrenamiento.getDuracionMinutos()
        );
    }
}
