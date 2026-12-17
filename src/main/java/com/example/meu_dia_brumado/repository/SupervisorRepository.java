package com.example.meu_dia_brumado.repository;

import com.example.meu_dia_brumado.model.Supervisor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SupervisorRepository extends JpaRepository<Supervisor, Long> {
    boolean existsByUsuarioId(Long usuarioId);
    boolean existsByMatricula(String matricula);
}
