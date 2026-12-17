package com.example.meu_dia_brumado.controller;

import com.example.meu_dia_brumado.model.ConfiguracaoPrivacidade;
import com.example.meu_dia_brumado.service.ConfiguracaoPrivacidadeService;
import java.util.List;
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
@RequestMapping("/api/admin/configuracoes-privacidade")
public class ConfiguracaoPrivacidadeController {
    private final ConfiguracaoPrivacidadeService service;

    public ConfiguracaoPrivacidadeController(ConfiguracaoPrivacidadeService service) { this.service = service; }

    @GetMapping
    public List<ConfiguracaoPrivacidade> listar() { return service.listar(); }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public ConfiguracaoPrivacidade criar(@RequestParam String nome, @RequestParam String valor,
            @RequestParam(defaultValue = "false") boolean notificacoesDiscretas,
            @RequestParam(required = false) String preferenciasNotificacao) {
        return service.criar(nome, valor, notificacoesDiscretas, preferenciasNotificacao);
    }

    @PutMapping("/{id}")
    public ConfiguracaoPrivacidade atualizar(@PathVariable Long id, @RequestParam String valor,
            @RequestParam(defaultValue = "false") boolean notificacoesDiscretas,
            @RequestParam(required = false) String preferenciasNotificacao) {
        return service.atualizar(id, valor, notificacoesDiscretas, preferenciasNotificacao);
    }
}
