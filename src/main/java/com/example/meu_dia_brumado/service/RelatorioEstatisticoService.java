package com.example.meu_dia_brumado.service;

import com.example.meu_dia_brumado.model.RelatorioEstatistico;
import com.example.meu_dia_brumado.repository.OcorrenciaRepository;
import com.example.meu_dia_brumado.repository.RegiaoRepository;
import com.example.meu_dia_brumado.repository.RelatorioEstatisticoRepository;
import com.example.meu_dia_brumado.repository.RondaRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional
public class RelatorioEstatisticoService {
    private final RondaRepository rondas;
    private final OcorrenciaRepository ocorrencias;
    private final RegiaoRepository regioes;
    private final RelatorioEstatisticoRepository relatorios;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public RelatorioEstatisticoService(RondaRepository rondas, OcorrenciaRepository ocorrencias,
            RegiaoRepository regioes, RelatorioEstatisticoRepository relatorios) {
        this.rondas = rondas;
        this.ocorrencias = ocorrencias;
        this.regioes = regioes;
        this.relatorios = relatorios;
    }

    public RelatorioEstatistico gerar(LocalDate inicio, LocalDate fim) {
        LocalDate primeiro = inicio == null ? LocalDate.now().withDayOfMonth(1) : inicio;
        LocalDate ultimo = fim == null ? LocalDate.now() : fim;
        if (ultimo.isBefore(primeiro)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Período inválido");
        }
        LocalDateTime de = primeiro.atStartOfDay();
        LocalDateTime ate = ultimo.plusDays(1).atStartOfDay().minusNanos(1);
        List<Map<String, Object>> porRegiao = regioes.findAll().stream().map(regiao -> {
            Map<String, Object> item = new LinkedHashMap<>();
            item.put("regiao", regiao.getNome());
            item.put("municipio", regiao.getMunicipio());
            item.put("rondas", rondas.countByRegiaoIdAndDataHoraBetween(regiao.getId(), de, ate));
            item.put("ocorrencias", ocorrencias.countByRegiaoIdAndDataHoraBetween(regiao.getId(), de, ate));
            item.put("descumprimentos", ocorrencias
                    .countByRegiaoIdAndDescumprimentoMedidaTrueAndDataHoraBetween(regiao.getId(), de, ate));
            return item;
        }).toList();
        Map<String, Object> indicadores = new LinkedHashMap<>();
        indicadores.put("inicio", primeiro.toString());
        indicadores.put("fim", ultimo.toString());
        indicadores.put("rondas", rondas.countByDataHoraBetween(de, ate));
        indicadores.put("ocorrencias", ocorrencias.countByDataHoraBetween(de, ate));
        indicadores.put("descumprimentos", ocorrencias.countByDescumprimentoMedidaTrueAndDataHoraBetween(de, ate));
        indicadores.put("porRegiao", porRegiao);

        try {
            String json = objectMapper.writeValueAsString(indicadores);
            return relatorios.save(new RelatorioEstatistico(primeiro + " a " + ultimo, LocalDate.now(), json));
        } catch (JsonProcessingException ex) {
            throw new IllegalStateException("Não foi possível serializar os indicadores do relatório", ex);
        }
    }

    @Transactional(readOnly = true)
    public RelatorioEstatistico consultar(Long id) {
        return relatorios.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Relatório não encontrado"));
    }
}
