package com.example.meu_dia_brumado.repository;

import com.example.meu_dia_brumado.model.PerfilAcesso;
import com.example.meu_dia_brumado.model.UsuarioAdministrativo;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

@SuppressWarnings("unused")
public interface UsuarioAdministrativoRepository extends JpaRepository<UsuarioAdministrativo, Long> {
    Optional<UsuarioAdministrativo> findByEmailHash(String emailHash);
    boolean existsByEmailHash(String emailHash);
    long countByPerfil_NomeAndAtivoTrue(String nome);
}
