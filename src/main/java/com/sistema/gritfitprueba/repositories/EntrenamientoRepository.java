package com.sistema.gritfitprueba.repositories;

import com.sistema.gritfitprueba.model.Entrenamiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EntrenamientoRepository extends JpaRepository<Entrenamiento, Integer> {
    List<Entrenamiento> findByUsuarioEmail(String email);
}
