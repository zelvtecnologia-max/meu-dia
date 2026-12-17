package com.example.meu_dia_brumado.repository;

import com.example.meu_dia_brumado.model.Usuaria;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UsuariaRepository extends JpaRepository<Usuaria, Long> {
    Optional<Usuaria> findByEmailHash(String emailHash);
    boolean existsByEmailHash(String emailHash);
}
