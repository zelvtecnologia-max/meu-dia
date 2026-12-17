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
@Table(name = "informacoes_seguranca")
public class InformacaoSeguranca {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "perfil_apoio_id", nullable = false)
    private Long perfilApoioId;

    @Convert(converter = SensitiveDataConverter.class)
    @Column(nullable = false, length = 1200)
    private String titulo;

    @Convert(converter = SensitiveDataConverter.class)
    @Column(nullable = false, columnDefinition = "TEXT")
    private String descricao;

    @Column(name = "data_atualizacao", nullable = false)
    private LocalDateTime dataAtualizacao;

    protected InformacaoSeguranca() {
    }

    public InformacaoSeguranca(Long perfilApoioId, String titulo, String descricao, LocalDateTime dataAtualizacao) {
        this.perfilApoioId = perfilApoioId;
        this.titulo = titulo;
        this.descricao = descricao;
        this.dataAtualizacao = dataAtualizacao;
    }

    public Long getId() { return id; }
    public Long getPerfilApoioId() { return perfilApoioId; }
    public String getTitulo() { return titulo; }
    public String getDescricao() { return descricao; }
    public LocalDateTime getDataAtualizacao() { return dataAtualizacao; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public void setDataAtualizacao(LocalDateTime dataAtualizacao) { this.dataAtualizacao = dataAtualizacao; }
}
