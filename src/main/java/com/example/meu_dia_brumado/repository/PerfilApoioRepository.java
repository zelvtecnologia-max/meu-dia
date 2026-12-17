package com.example.meu_dia_brumado.repository;

import com.example.meu_dia_brumado.model.PerfilApoio;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PerfilApoioRepository extends JpaRepository<PerfilApoio, Long> {
    Optional<PerfilApoio> findByUsuariaId(Long usuariaId);
}
