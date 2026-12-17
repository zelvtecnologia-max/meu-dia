package com.example.meu_dia_brumado.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "configuracoes_privacidade")
public class ConfiguracaoPrivacidade {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false, unique = true, length = 120) private String nome;
    @Column(nullable = false, length = 500) private String valor;
    @Column(name = "data_atualizacao", nullable = false) private LocalDate dataAtualizacao;
    @Column(name = "notificacoes_discretas", nullable = false) private boolean notificacoesDiscretas;
    @Column(name = "preferencias_notificacao", length = 300) private String preferenciasNotificacao;

    protected ConfiguracaoPrivacidade() {}

    public ConfiguracaoPrivacidade(String nome, String valor, LocalDate dataAtualizacao,
                                   boolean notificacoesDiscretas, String preferenciasNotificacao) {
        this.nome = nome; this.valor = valor; this.dataAtualizacao = dataAtualizacao;
        this.notificacoesDiscretas = notificacoesDiscretas;
        this.preferenciasNotificacao = preferenciasNotificacao;
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public String getValor() { return valor; }
    public LocalDate getDataAtualizacao() { return dataAtualizacao; }
    public boolean isNotificacoesDiscretas() { return notificacoesDiscretas; }
    public String getPreferenciasNotificacao() { return preferenciasNotificacao; }
    public void atualizar(String valor, LocalDate dataAtualizacao, boolean notificacoesDiscretas,
                          String preferenciasNotificacao) {
        this.valor = valor; this.dataAtualizacao = dataAtualizacao;
        this.notificacoesDiscretas = notificacoesDiscretas;
        this.preferenciasNotificacao = preferenciasNotificacao;
    }
}
