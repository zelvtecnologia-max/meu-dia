package com.example.meu_dia_brumado.repository;

import com.example.meu_dia_brumado.model.RegistroAuditoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RegistroAuditoriaRepository extends JpaRepository<RegistroAuditoria, Long> {
    java.util.List<RegistroAuditoria> findTop500ByOrderByDataHoraDesc();
}
