package com.example.meu_dia_brumado.controller;

import com.example.meu_dia_brumado.model.ConteudoEducativo;
import com.example.meu_dia_brumado.service.ConteudoPublicoService;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/conteudos")
public class ConteudoPublicoController {

    private final ConteudoPublicoService conteudoService;

    public ConteudoPublicoController(ConteudoPublicoService conteudoService) {
        this.conteudoService = conteudoService;
    }

    @GetMapping("/educativos")
    public List<ConteudoEducativo> listarConteudos() {
        return conteudoService.listarConteudos();
    }

    @GetMapping("/educativos/{id}")
    public ConteudoEducativo consultarConteudo(@PathVariable Long id) {
        return conteudoService.consultarConteudo(id);
    }

    @GetMapping("/testemunhos")
    public List<Map<String, Object>> listarTestemunhosAutorizados() {
        return conteudoService.listarTestemunhosAutorizados();
    }
}
