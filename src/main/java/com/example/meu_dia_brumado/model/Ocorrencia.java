package com.example.meu_dia_brumado.model;

import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "ocorrencias")
public class Ocorrencia {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Convert(converter = SensitiveDataConverter.class)
    @Column(nullable = false, columnDefinition = "TEXT") private String descricao;
    @Column(name = "data_hora", nullable = false) private LocalDateTime dataHora;
    @Convert(converter = SensitiveDataConverter.class)
    @Column(nullable = false, length = 1800) private String local;
    @Column(nullable = false, length = 120) private String situacao;
    @Convert(converter = SensitiveDataConverter.class)
    @Column(columnDefinition = "TEXT") private String observacoes;
    @Column(name = "vitima_id", nullable = false) private Long vitimaId;
    @Column(name = "agressor_id") private Long agressorId;
    @Column(name = "regiao_id", nullable = false) private Long regiaoId;
    @Column(name = "medida_protetiva_id") private Long medidaProtetivaId;
    @Column(name = "ronda_id") private Long rondaId;
    @Column(name = "descumprimento_medida", nullable = false) private boolean descumprimentoMedida;
    protected Ocorrencia() {}
    public Ocorrencia(String descricao, LocalDateTime dataHora, String local, String situacao,
                      String observacoes, Long vitimaId, Long agressorId, Long regiaoId,
                      Long medidaProtetivaId, Long rondaId, boolean descumprimentoMedida) {
        this.descricao = descricao; this.dataHora = dataHora; this.local = local; this.situacao = situacao;
        this.observacoes = observacoes; this.vitimaId = vitimaId; this.agressorId = agressorId;
        this.regiaoId = regiaoId; this.medidaProtetivaId = medidaProtetivaId; this.rondaId = rondaId;
        this.descumprimentoMedida = descumprimentoMedida;
    }
    public Long getId() { return id; }
    public String getDescricao() { return descricao; }
    public LocalDateTime getDataHora() { return dataHora; }
    public String getLocal() { return local; }
    public String getSituacao() { return situacao; }
    public String getObservacoes() { return observacoes; }
    public Long getVitimaId() { return vitimaId; }
    public Long getAgressorId() { return agressorId; }
    public Long getRegiaoId() { return regiaoId; }
    public Long getMedidaProtetivaId() { return medidaProtetivaId; }
    public Long getRondaId() { return rondaId; }
    public boolean isDescumprimentoMedida() { return descumprimentoMedida; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public void setSituacao(String situacao) { this.situacao = situacao; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }
}
