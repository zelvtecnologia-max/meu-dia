package com.example.meu_dia_brumado.repository;

import com.example.meu_dia_brumado.model.PerfilAcesso;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PerfilAcessoRepository extends JpaRepository<PerfilAcesso, Long> {
    Optional<PerfilAcesso> findByNomeIgnoreCase(String nome);
}
