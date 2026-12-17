package com.example.meu_dia_brumado.repository;

import com.example.meu_dia_brumado.model.Vitima;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VitimaRepository extends JpaRepository<Vitima, Long> {
    boolean existsByCpfHash(String cpfHash);
}
