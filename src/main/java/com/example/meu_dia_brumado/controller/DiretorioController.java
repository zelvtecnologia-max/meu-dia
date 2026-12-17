package com.example.meu_dia_brumado.controller;

import com.example.meu_dia_brumado.model.CanalOficial;
import com.example.meu_dia_brumado.model.Instituicao;
import com.example.meu_dia_brumado.model.ServicoAtendimento;
import com.example.meu_dia_brumado.service.DiretorioConsultaService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/diretorio")
public class DiretorioController {

    private final DiretorioConsultaService diretorioService;

    public DiretorioController(DiretorioConsultaService diretorioService) {
        this.diretorioService = diretorioService;
    }

    @GetMapping("/instituicoes")
    public List<Instituicao> listarInstituicoes() {
        return diretorioService.listarInstituicoes();
    }

    @GetMapping("/instituicoes/{id}")
    public Instituicao consultarInstituicao(@PathVariable Long id) {
        return diretorioService.consultarInstituicao(id);
    }

    @GetMapping("/instituicoes/{id}/servicos")
    public List<ServicoAtendimento> listarServicos(@PathVariable Long id) {
        return diretorioService.listarServicos(id);
    }

    @GetMapping("/canais-oficiais")
    public List<CanalOficial> listarCanaisOficiais() {
        return diretorioService.listarCanaisOficiais();
    }
}
