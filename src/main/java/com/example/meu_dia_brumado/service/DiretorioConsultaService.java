package com.example.meu_dia_brumado.service;

import com.example.meu_dia_brumado.model.CanalOficial;
import com.example.meu_dia_brumado.model.Instituicao;
import com.example.meu_dia_brumado.model.ServicoAtendimento;
import com.example.meu_dia_brumado.repository.CanalOficialRepository;
import com.example.meu_dia_brumado.repository.InstituicaoRepository;
import com.example.meu_dia_brumado.repository.ServicoAtendimentoRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class DiretorioConsultaService {

    private final InstituicaoRepository instituicaoRepository;
    private final ServicoAtendimentoRepository servicoRepository;
    private final CanalOficialRepository canalRepository;

    public DiretorioConsultaService(
            InstituicaoRepository instituicaoRepository,
            ServicoAtendimentoRepository servicoRepository,
            CanalOficialRepository canalRepository) {
        this.instituicaoRepository = instituicaoRepository;
        this.servicoRepository = servicoRepository;
        this.canalRepository = canalRepository;
    }

    public List<Instituicao> listarInstituicoes() {
        return instituicaoRepository.findAll();
    }

    public Instituicao consultarInstituicao(Long id) {
        return instituicaoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Instituição não encontrada"));
    }

    public List<ServicoAtendimento> listarServicos(Long instituicaoId) {
        if (!instituicaoRepository.existsById(instituicaoId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Instituição não encontrada");
        }
        return servicoRepository.findByInstituicaoIdOrderByNomeAsc(instituicaoId);
    }

    public List<CanalOficial> listarCanaisOficiais() {
        return canalRepository.findAll();
    }
}
