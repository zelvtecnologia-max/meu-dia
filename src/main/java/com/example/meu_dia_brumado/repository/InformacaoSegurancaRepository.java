package com.example.meu_dia_brumado.repository;

import com.example.meu_dia_brumado.model.InformacaoSeguranca;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InformacaoSegurancaRepository extends JpaRepository<InformacaoSeguranca, Long> {
    List<InformacaoSeguranca> findByPerfilApoioIdOrderByDataAtualizacaoDesc(Long perfilApoioId);
}
