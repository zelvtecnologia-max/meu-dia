package com.example.meu_dia_brumado.model;

import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "medidas_protetivas")
public class MedidaProtetiva {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Convert(converter = SensitiveDataConverter.class)
    @Column(nullable = false, length = 600) private String identificacao;
    @Convert(converter = SensitiveDataConverter.class)
    @Column(nullable = false, length = 900) private String tipo;
    @Column(name = "data_inicio", nullable = false) private LocalDate dataInicio;
    @Column(name = "data_fim") private LocalDate dataFim;
    @Column(nullable = false, length = 30) private String status;
    @Column(name = "vitima_id", nullable = false) private Long vitimaId;
    @Column(name = "agressor_id") private Long agressorId;
    protected MedidaProtetiva() {}
    public MedidaProtetiva(String identificacao, String tipo, LocalDate dataInicio,
                           LocalDate dataFim, String status, Long vitimaId, Long agressorId) {
        this.identificacao = identificacao; this.tipo = tipo; this.dataInicio = dataInicio;
        this.dataFim = dataFim; this.status = status; this.vitimaId = vitimaId;
        this.agressorId = agressorId;
    }
    public Long getId() { return id; }
    public String getIdentificacao() { return identificacao; }
    public String getTipo() { return tipo; }
    public LocalDate getDataInicio() { return dataInicio; }
    public LocalDate getDataFim() { return dataFim; }
    public String getStatus() { return status; }
    public Long getVitimaId() { return vitimaId; }
    public Long getAgressorId() { return agressorId; }
    public void setDataFim(LocalDate dataFim) { this.dataFim = dataFim; }
    public void setStatus(String status) { this.status = status; }
}
