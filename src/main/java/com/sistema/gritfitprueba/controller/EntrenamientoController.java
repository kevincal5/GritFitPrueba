package com.sistema.gritfitprueba.controller;

import com.sistema.gritfitprueba.dto.EntrenamientoRequestDTO;
import com.sistema.gritfitprueba.dto.EntrenamientoResponseDTO;
import com.sistema.gritfitprueba.service.EntrenamientoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/entrenamientos")
@RequiredArgsConstructor
public class EntrenamientoController {
    private final EntrenamientoService entrenamientoService;

    @PostMapping
    public ResponseEntity<EntrenamientoResponseDTO> crearEntrenamiento(
            @RequestBody EntrenamientoRequestDTO request,
            Authentication authentication
    ){
        return ResponseEntity.ok(entrenamientoService.guardarEntrenamiento(request, authentication.getName()));
    }

    @GetMapping
    public ResponseEntity<List<EntrenamientoResponseDTO>> listarEntrenamientos(Authentication authentication){
        return ResponseEntity.ok(entrenamientoService.listarEntrenamientosPorUsuario(authentication.getName()));
    }
}
