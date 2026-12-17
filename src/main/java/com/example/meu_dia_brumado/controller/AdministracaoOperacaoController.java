package com.example.meu_dia_brumado.controller;

import com.example.meu_dia_brumado.model.Agente;
import com.example.meu_dia_brumado.model.Regiao;
import com.example.meu_dia_brumado.model.Supervisor;
import com.example.meu_dia_brumado.service.OperacaoService;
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
@RequestMapping("/api/admin")
public class AdministracaoOperacaoController {
    private final OperacaoService service;

    public AdministracaoOperacaoController(OperacaoService service) { this.service = service; }

    @GetMapping("/regioes")
    public List<Regiao> listarRegioes() { return service.listarRegioes(); }

    @PostMapping("/regioes") @ResponseStatus(HttpStatus.CREATED)
    public Regiao cadastrarRegiao(@RequestParam String nome, @RequestParam String municipio) {
        return service.cadastrarRegiao(nome, municipio);
    }

    @PutMapping("/regioes/{id}")
    public Regiao atualizarRegiao(@PathVariable Long id, @RequestParam String nome, @RequestParam String municipio) {
        return service.atualizarRegiao(id, nome, municipio);
    }

    @GetMapping("/agentes")
    public List<Agente> listarAgentes() { return service.listarAgentes(); }

    @PostMapping("/agentes") @ResponseStatus(HttpStatus.CREATED)
    public Agente cadastrarAgente(@RequestParam Long usuarioId, @RequestParam String matricula,
            @RequestParam(required = false) String posto, @RequestParam(required = false) String contato) {
        return service.cadastrarAgente(usuarioId, matricula, posto, contato);
    }

    @GetMapping("/supervisores")
    public List<Supervisor> listarSupervisores() { return service.listarSupervisores(); }

    @PostMapping("/supervisores") @ResponseStatus(HttpStatus.CREATED)
    public Supervisor cadastrarSupervisor(@RequestParam Long usuarioId, @RequestParam String matricula,
            @RequestParam(required = false) String setor) {
        return service.cadastrarSupervisor(usuarioId, matricula, setor);
    }
}
