package com.example.meu_dia_brumado.repository;

import com.example.meu_dia_brumado.model.MedidaProtetiva;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedidaProtetivaRepository extends JpaRepository<MedidaProtetiva, Long> {
    List<MedidaProtetiva> findByVitimaIdOrderByDataInicioDesc(Long vitimaId);
    List<MedidaProtetiva> findByStatusAndDataFimIsNotNullAndDataFimLessThanEqual(String status, LocalDate limite);
}
