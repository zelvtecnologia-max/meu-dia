package com.example.meu_dia_brumado.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "relatorios_estatisticos")
public class RelatorioEstatistico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idRelatorio;

    @Column(nullable = false, length = 80)
    private String periodo;

    @Column(nullable = false)
    private LocalDate dataGeracao;

    @Lob
    @Column(nullable = false)
    private String indicadoresAnonimizados;

    protected RelatorioEstatistico() { }

    public RelatorioEstatistico(String periodo, LocalDate dataGeracao, String indicadoresAnonimizados) {
        this.periodo = periodo;
        this.dataGeracao = dataGeracao;
        this.indicadoresAnonimizados = indicadoresAnonimizados;
    }

    public Long getIdRelatorio() { return idRelatorio; }
    public String getPeriodo() { return periodo; }
    public LocalDate getDataGeracao() { return dataGeracao; }
    public String getIndicadoresAnonimizados() { return indicadoresAnonimizados; }
}
