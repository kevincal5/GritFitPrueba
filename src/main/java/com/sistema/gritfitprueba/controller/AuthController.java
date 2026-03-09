package com.sistema.gritfitprueba.controller;

import com.sistema.gritfitprueba.dto.LoginRequestDTO;
import com.sistema.gritfitprueba.dto.UsuarioDTO;
import com.sistema.gritfitprueba.service.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UsuarioService usuarioService;

    @PostMapping("/login")
    public ResponseEntity<UsuarioDTO> login(@Valid @RequestBody LoginRequestDTO loginDto) {
        return ResponseEntity.ok(usuarioService.login(loginDto));
    }
}
