package com.example.meu_dia_brumado.repository;

import com.example.meu_dia_brumado.model.Regiao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RegiaoRepository extends JpaRepository<Regiao, Long> {
    boolean existsByNomeIgnoreCaseAndMunicipioIgnoreCase(String nome, String municipio);
}
