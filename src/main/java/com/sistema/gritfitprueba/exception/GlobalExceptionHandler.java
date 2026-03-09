package com.sistema.gritfitprueba.exception;

import com.sistema.gritfitprueba.dto.ErrorRespuesta;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorRespuesta> handleDuplicateKey(DataIntegrityViolationException e) {
        String mensaje = "Error de Integridad: El nombre de usuario o email ya existe";

        ErrorRespuesta error = new ErrorRespuesta(mensaje, HttpStatus.CONFLICT.value());

        return new ResponseEntity<>(error, HttpStatus.CONFLICT);
    }
}
