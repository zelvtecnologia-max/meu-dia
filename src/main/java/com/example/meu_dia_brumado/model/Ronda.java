package com.example.meu_dia_brumado.model;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "rondas")
public class Ronda {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(name = "data_hora", nullable = false) private LocalDateTime dataHora;
    @Column(nullable = false, length = 300) private String local;
    @Column(nullable = false, length = 120) private String situacao;
    @Column(length = 2000) private String observacoes;
    @Column(name = "regiao_id", nullable = false) private Long regiaoId;
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "ronda_agentes", joinColumns = @JoinColumn(name = "ronda_id"))
    @Column(name = "agente_id", nullable = false)
    private Set<Long> agentesIds = new LinkedHashSet<>();
    protected Ronda() {}
    public Ronda(LocalDateTime dataHora, String local, String situacao, String observacoes,
                  Long regiaoId, Set<Long> agentesIds) {
        this.dataHora = dataHora; this.local = local; this.situacao = situacao;
        this.observacoes = observacoes; this.regiaoId = regiaoId; this.agentesIds = agentesIds;
    }
    public Long getId() { return id; }
    public LocalDateTime getDataHora() { return dataHora; }
    public String getLocal() { return local; }
    public String getSituacao() { return situacao; }
    public String getObservacoes() { return observacoes; }
    public Long getRegiaoId() { return regiaoId; }
    public Set<Long> getAgentesIds() { return agentesIds; }
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }
    public void setLocal(String local) { this.local = local; }
    public void setSituacao(String situacao) { this.situacao = situacao; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }
    public void setRegiaoId(Long regiaoId) { this.regiaoId = regiaoId; }
    public void setAgentesIds(Set<Long> agentesIds) { this.agentesIds = agentesIds; }
}
