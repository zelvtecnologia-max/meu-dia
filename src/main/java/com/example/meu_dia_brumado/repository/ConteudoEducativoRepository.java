package com.example.meu_dia_brumado.repository;

import com.example.meu_dia_brumado.model.ConteudoEducativo;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConteudoEducativoRepository extends JpaRepository<ConteudoEducativo, Long> {
    List<ConteudoEducativo> findByPublicadoTrueOrderByDataRevisaoDesc();
    Optional<ConteudoEducativo> findByIdAndPublicadoTrue(Long id);
}
