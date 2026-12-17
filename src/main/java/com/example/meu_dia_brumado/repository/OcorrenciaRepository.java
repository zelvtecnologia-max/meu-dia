package com.example.meu_dia_brumado.repository;

import com.example.meu_dia_brumado.model.Ocorrencia;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OcorrenciaRepository extends JpaRepository<Ocorrencia, Long> {
    List<Ocorrencia> findByVitimaIdOrderByDataHoraDesc(Long vitimaId);
    List<Ocorrencia> findByAgressorIdOrderByDataHoraDesc(Long agressorId);
    List<Ocorrencia> findByRondaIdOrderByDataHoraDesc(Long rondaId);
    List<Ocorrencia> findAllByOrderByDataHoraDesc();
    long countByDataHoraBetween(LocalDateTime inicio, LocalDateTime fim);
    long countByDescumprimentoMedidaTrueAndDataHoraBetween(LocalDateTime inicio, LocalDateTime fim);
    long countByRegiaoIdAndDataHoraBetween(Long regiaoId, LocalDateTime inicio, LocalDateTime fim);
    long countByRegiaoIdAndDescumprimentoMedidaTrueAndDataHoraBetween(Long regiaoId, LocalDateTime inicio, LocalDateTime fim);
}
