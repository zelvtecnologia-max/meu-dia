package com.example.meu_dia_brumado.repository;

import com.example.meu_dia_brumado.model.ContatoConfianca;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContatoConfiancaRepository extends JpaRepository<ContatoConfianca, Long> {
    List<ContatoConfianca> findByPerfilApoioIdOrderByNomeAsc(Long perfilApoioId);
}
