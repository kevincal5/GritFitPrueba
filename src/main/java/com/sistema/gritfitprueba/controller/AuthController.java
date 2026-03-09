package com.sistema.gritfitprueba.controller;

import com.sistema.gritfitprueba.dto.AuthResponseDTO;
import com.sistema.gritfitprueba.dto.LoginRequestDTO;
import com.sistema.gritfitprueba.dto.UsuarioDTO;
import com.sistema.gritfitprueba.service.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Slf4j
public class AuthController {
    private final UsuarioService usuarioService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@Valid @RequestBody LoginRequestDTO loginDto) {
        // Log de nivel INFO: Rastreamos la intención
        log.info(">>> Solicitud de login recibida para el email: {}", loginDto.email());

        AuthResponseDTO response = usuarioService.login(loginDto);

        // Log de éxito
        log.info("<<< Login exitoso para el usuario con UUID: {}", response.usuario().idPublico());
        return ResponseEntity.ok(response);
    }
}
