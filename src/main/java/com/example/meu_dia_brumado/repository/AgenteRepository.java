package com.example.meu_dia_brumado.repository;

import com.example.meu_dia_brumado.model.Agente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AgenteRepository extends JpaRepository<Agente, Long> {
    boolean existsByUsuarioId(Long usuarioId);
    boolean existsByMatricula(String matricula);
}
