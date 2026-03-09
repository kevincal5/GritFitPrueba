package com.sistema.gritfitprueba.service;

import com.sistema.gritfitprueba.dto.UsuarioDTO;
import com.sistema.gritfitprueba.model.Usuario;
import com.sistema.gritfitprueba.repositories.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;

    public List<UsuarioDTO> findAll() {
        return usuarioRepository.findAll().stream().map(u -> new UsuarioDTO(u.getId(), u.getNombre(), u.getPassword(), u.getEmail())).toList();
    }

    public UsuarioDTO guardar(UsuarioDTO usuarioDTO) {
        log.info("Iniciando creación de usuario para: {}", usuarioDTO.email());

        Usuario usuario = new Usuario();
        usuario.setNombre(usuarioDTO.nombre());
        usuario.setPassword("123456");
        usuario.setEmail(usuarioDTO.email());

        Usuario guardado = usuarioRepository.save(usuario);

        return new UsuarioDTO(guardado.getId(), guardado.getNombre(), null, guardado.getEmail());
    }
}
