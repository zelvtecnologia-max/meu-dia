package com.example.meu_dia_brumado.repository;

import com.example.meu_dia_brumado.model.Testemunho;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TestemunhoRepository extends JpaRepository<Testemunho, Long> {
    List<Testemunho> findByAutorizadoPublicacaoTrueAndStatusOrderByDataPublicacaoDesc(String status);
}
