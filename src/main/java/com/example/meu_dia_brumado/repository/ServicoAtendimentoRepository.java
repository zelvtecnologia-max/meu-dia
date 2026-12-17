package com.example.meu_dia_brumado.repository;

import com.example.meu_dia_brumado.model.ServicoAtendimento;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServicoAtendimentoRepository extends JpaRepository<ServicoAtendimento, Long> {
    List<ServicoAtendimento> findByInstituicaoIdOrderByNomeAsc(Long instituicaoId);
}
