package com.example.meu_dia_brumado.repository;

import com.example.meu_dia_brumado.model.Ronda;
import java.util.List;
import java.time.LocalDateTime;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RondaRepository extends JpaRepository<Ronda, Long> {
    List<Ronda> findByRegiaoId(Long regiaoId);
    long countByDataHoraBetween(LocalDateTime inicio, LocalDateTime fim);
    long countByRegiaoIdAndDataHoraBetween(Long regiaoId, LocalDateTime inicio, LocalDateTime fim);
}
