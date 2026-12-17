package com.example.meu_dia_brumado.repository;

import com.example.meu_dia_brumado.model.AlertaMedida;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlertaMedidaRepository extends JpaRepository<AlertaMedida, Long> {
    boolean existsByMedidaProtetivaIdAndTipoAndReferencia(Long medidaProtetivaId, String tipo, String referencia);
    List<AlertaMedida> findByStatusOrderByDataHoraDesc(String status);
}
