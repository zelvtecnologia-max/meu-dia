package com.example.meu_dia_brumado.controller;

import com.example.meu_dia_brumado.model.Agente;
import com.example.meu_dia_brumado.model.Agressor;
import com.example.meu_dia_brumado.model.MedidaProtetiva;
import com.example.meu_dia_brumado.model.Ocorrencia;
import com.example.meu_dia_brumado.model.Regiao;
import com.example.meu_dia_brumado.model.Ronda;
import com.example.meu_dia_brumado.model.Vitima;
import com.example.meu_dia_brumado.service.OperacaoService;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/operacao")
public class OperacaoController {
    private final OperacaoService service;

    public OperacaoController(OperacaoService service) { this.service = service; }

    @GetMapping("/regioes") public List<Regiao> regioes() { return service.listarRegioes(); }
    @GetMapping("/agentes") public List<Agente> agentes() { return service.listarAgentes(); }

    @GetMapping("/vitimas") public List<Map<String, Object>> vitimas() { return service.listarVitimas(); }
    @GetMapping("/vitimas/{id}") public Vitima vitima(@PathVariable Long id) { return service.buscarVitima(id); }

    @PostMapping("/vitimas") @ResponseStatus(HttpStatus.CREATED)
    public Vitima cadastrarVitima(@RequestParam String nome, @RequestParam String cpf,
            @RequestParam String endereco, @RequestParam String telefone) {
        return service.cadastrarVitima(nome, cpf, endereco, telefone);
    }

    @PutMapping("/vitimas/{id}")
    public Vitima atualizarVitima(@PathVariable Long id, @RequestParam String nome,
            @RequestParam String cpf, @RequestParam String endereco, @RequestParam String telefone) {
        return service.atualizarVitima(id, nome, cpf, endereco, telefone);
    }

    @GetMapping("/vitimas/{id}/historico") public List<Ocorrencia> historicoVitima(@PathVariable Long id) {
        return service.historicoVitima(id);
    }

    @GetMapping("/vitimas/{id}/medidas") public List<MedidaProtetiva> medidasVitima(@PathVariable Long id) {
        return service.listarMedidasDaVitima(id);
    }

    @GetMapping("/agressores") public List<Map<String, Object>> agressores() { return service.listarAgressores(); }
    @GetMapping("/agressores/{id}") public Agressor agressor(@PathVariable Long id) { return service.buscarAgressor(id); }

    @PostMapping("/agressores") @ResponseStatus(HttpStatus.CREATED)
    public Agressor cadastrarAgressor(@RequestParam String nome,
            @RequestParam(required = false) String cpf, @RequestParam(required = false) String endereco,
            @RequestParam(required = false) String telefone) {
        return service.cadastrarAgressor(nome, cpf, endereco, telefone);
    }

    @PutMapping("/agressores/{id}")
    public Agressor atualizarAgressor(@PathVariable Long id, @RequestParam String nome,
            @RequestParam(required = false) String cpf, @RequestParam(required = false) String endereco,
            @RequestParam(required = false) String telefone) {
        return service.atualizarAgressor(id, nome, cpf, endereco, telefone);
    }

    @GetMapping("/agressores/{id}/historico") public List<Ocorrencia> historicoAgressor(@PathVariable Long id) {
        return service.historicoAgressor(id);
    }

    @GetMapping("/rondas") public List<Ronda> rondas() { return service.listarRondas(); }

    @GetMapping("/rondas/{id}/ocorrencias") public List<Ocorrencia> ocorrenciasDaRonda(@PathVariable Long id) {
        return service.ocorrenciasDaRonda(id);
    }

    @PostMapping("/rondas") @ResponseStatus(HttpStatus.CREATED)
    public Ronda cadastrarRonda(@RequestParam LocalDateTime dataHora, @RequestParam String local,
            @RequestParam String situacao, @RequestParam(required = false) String observacoes,
            @RequestParam Long regiaoId, @RequestParam Set<Long> agentesIds) {
        return service.cadastrarRonda(dataHora, local, situacao, observacoes, regiaoId, agentesIds);
    }

    @PutMapping("/rondas/{id}")
    public Ronda atualizarRonda(@PathVariable Long id, @RequestParam LocalDateTime dataHora,
            @RequestParam String local, @RequestParam String situacao,
            @RequestParam(required = false) String observacoes, @RequestParam Long regiaoId,
            @RequestParam Set<Long> agentesIds) {
        return service.atualizarRonda(id, dataHora, local, situacao, observacoes, regiaoId, agentesIds);
    }

    @GetMapping("/ocorrencias") public List<Ocorrencia> ocorrencias() { return service.listarOcorrencias(); }

    @PostMapping("/ocorrencias") @ResponseStatus(HttpStatus.CREATED)
    public Ocorrencia cadastrarOcorrencia(@RequestParam String descricao, @RequestParam LocalDateTime dataHora,
            @RequestParam String local, @RequestParam String situacao,
            @RequestParam(required = false) String observacoes, @RequestParam Long vitimaId,
            @RequestParam(required = false) Long agressorId, @RequestParam Long regiaoId,
            @RequestParam(required = false) Long medidaProtetivaId,
            @RequestParam(required = false) Long rondaId,
            @RequestParam(defaultValue = "false") boolean descumprimentoMedida) {
        return service.cadastrarOcorrencia(descricao, dataHora, local, situacao, observacoes,
                vitimaId, agressorId, regiaoId, medidaProtetivaId, rondaId, descumprimentoMedida);
    }

    @PutMapping("/ocorrencias/{id}")
    public Ocorrencia atualizarOcorrencia(@PathVariable Long id, @RequestParam String descricao,
            @RequestParam String situacao, @RequestParam(required = false) String observacoes) {
        return service.atualizarOcorrencia(id, descricao, situacao, observacoes);
    }

    @GetMapping("/medidas-protetivas") public List<MedidaProtetiva> medidas() { return service.listarMedidas(); }

    @PostMapping("/medidas-protetivas") @ResponseStatus(HttpStatus.CREATED)
    public MedidaProtetiva cadastrarMedida(@RequestParam String identificacao, @RequestParam String tipo,
            @RequestParam LocalDate dataInicio, @RequestParam(required = false) LocalDate dataFim,
            @RequestParam String status, @RequestParam Long vitimaId,
            @RequestParam(required = false) Long agressorId) {
        return service.cadastrarMedida(identificacao, tipo, dataInicio, dataFim, status, vitimaId, agressorId);
    }

    @PutMapping("/medidas-protetivas/{id}")
    public MedidaProtetiva atualizarMedida(@PathVariable Long id,
            @RequestParam(required = false) LocalDate dataFim, @RequestParam String status) {
        return service.atualizarMedida(id, dataFim, status);
    }
}
