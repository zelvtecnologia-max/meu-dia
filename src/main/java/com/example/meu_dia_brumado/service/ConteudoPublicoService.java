package com.example.meu_dia_brumado.service;

import com.example.meu_dia_brumado.model.ConteudoEducativo;
import com.example.meu_dia_brumado.repository.ConteudoEducativoRepository;
import com.example.meu_dia_brumado.repository.TestemunhoRepository;
import java.util.List;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ConteudoPublicoService {

    private static final String STATUS_PUBLICADO = "PUBLICADO";

    private final ConteudoEducativoRepository conteudoRepository;
    private final TestemunhoRepository testemunhoRepository;

    public ConteudoPublicoService(
            ConteudoEducativoRepository conteudoRepository,
            TestemunhoRepository testemunhoRepository) {
        this.conteudoRepository = conteudoRepository;
        this.testemunhoRepository = testemunhoRepository;
    }

    public List<ConteudoEducativo> listarConteudos() {
        return conteudoRepository.findByPublicadoTrueOrderByDataRevisaoDesc();
    }

    public ConteudoEducativo consultarConteudo(Long id) {
        return conteudoRepository.findByIdAndPublicadoTrue(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Conteúdo não encontrado"));
    }

    public List<Map<String, Object>> listarTestemunhosAutorizados() {
        return testemunhoRepository
                .findByAutorizadoPublicacaoTrueAndStatusOrderByDataPublicacaoDesc(STATUS_PUBLICADO).stream()
                .map(t -> {
                    Map<String, Object> testemunho = new LinkedHashMap<>();
                    testemunho.put("id", t.getId());
                    testemunho.put("texto", t.getTexto());
                    testemunho.put("dataPublicacao", t.getDataPublicacao());
                    return testemunho;
                })
                .toList();
    }
}
