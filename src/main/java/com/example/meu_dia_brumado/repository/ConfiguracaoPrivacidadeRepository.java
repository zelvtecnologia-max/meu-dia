package com.example.meu_dia_brumado.repository;

import com.example.meu_dia_brumado.model.ConfiguracaoPrivacidade;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConfiguracaoPrivacidadeRepository extends JpaRepository<ConfiguracaoPrivacidade, Long> {
    Optional<ConfiguracaoPrivacidade> findByNome(String nome);
}
