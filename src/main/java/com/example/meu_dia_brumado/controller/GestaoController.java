package com.example.meu_dia_brumado.controller;

import com.example.meu_dia_brumado.model.AlertaMedida;
import com.example.meu_dia_brumado.model.RelatorioEstatistico;
import com.example.meu_dia_brumado.service.AlertasMedidaService;
import com.example.meu_dia_brumado.service.RelatorioEstatisticoService;
import java.time.LocalDate;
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
@RequestMapping("/api/gestao")
public class GestaoController {
    private final AlertasMedidaService alertas;
    private final RelatorioEstatisticoService relatorios;
    public GestaoController(AlertasMedidaService alertas, RelatorioEstatisticoService relatorios) {
        this.alertas = alertas; this.relatorios = relatorios;
    }
    @GetMapping("/alertas") public List<AlertaMedida> alertasAtivos() { return alertas.listarAlertasAtivos(); }
    @PutMapping("/alertas/{id}/tratar") public AlertaMedida tratarAlerta(@PathVariable Long id) {
        return alertas.marcarTratado(id);
    }
    @PostMapping("/relatorios") @ResponseStatus(HttpStatus.CREATED)
    public RelatorioEstatistico relatorio(
            @RequestParam(required = false) LocalDate inicio,
            @RequestParam(required = false) LocalDate fim) { return relatorios.gerar(inicio, fim); }

    @GetMapping("/relatorios/{id}") public RelatorioEstatistico consultarRelatorio(@PathVariable Long id) {
        return relatorios.consultar(id);
    }
}
