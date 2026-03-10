package com.sistema.gritfitprueba.service;

import com.sistema.gritfitprueba.dto.EntrenamientoRequestDTO;
import com.sistema.gritfitprueba.dto.EntrenamientoResponseDTO;
import com.sistema.gritfitprueba.mapper.EntrenamientoMapper;
import com.sistema.gritfitprueba.model.Entrenamiento;
import com.sistema.gritfitprueba.model.Usuario;
import com.sistema.gritfitprueba.repositories.EntrenamientoRepository;
import com.sistema.gritfitprueba.repositories.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EntrenamientoService {
    private final EntrenamientoRepository entrenamientoRepository;
    private final UsuarioRepository usuarioRepository;
    private final EntrenamientoMapper entrenamientoMapper;

    public EntrenamientoResponseDTO guardarEntrenamiento(EntrenamientoRequestDTO request, String email){
        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Entrenamiento entrenamiento = entrenamientoMapper.toEntity(request, usuario);
        Entrenamiento guardado = entrenamientoRepository.save(entrenamiento);

        return entrenamientoMapper.toResponse(guardado);
    }

    public List<EntrenamientoResponseDTO> listarEntrenamientosPorUsuario(String email){
        return entrenamientoRepository.findByUsuarioEmail(email)
                .stream()
                .map(entrenamientoMapper::toResponse)
                .toList();
    }
}
