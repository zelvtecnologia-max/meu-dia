package com.example.meu_dia_brumado.controller;

import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InicioController {

    @GetMapping("/")
    public Map<String, Object> inicio() {
        return Map.of(
                "status", "online",
                "mensagem", "Backend Meu Dia ativo",
                "rotas", Map.of(
                        "csrf", "/api/csrf",
                        "canaisOficiais", "/api/diretorio/canais-oficiais",
                        "conteudosEducativos", "/api/conteudos/educativos"));
    }
}
