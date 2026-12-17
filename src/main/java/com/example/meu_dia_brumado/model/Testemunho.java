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
@Table(name = "testemunhos")
public class Testemunho {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Convert(converter = SensitiveDataConverter.class)
    @Column(nullable = false, columnDefinition = "TEXT")
    private String texto;

    @Column(name = "data_publicacao")
    private LocalDate dataPublicacao;

    @Column(name = "data_autorizacao")
    private LocalDate dataAutorizacao;

    @Column(nullable = false, length = 30)
    private String status;

    @Column(name = "autorizado_publicacao", nullable = false)
    private boolean autorizadoPublicacao;

    protected Testemunho() {
    }

    public Testemunho(String texto, LocalDate dataPublicacao, String status,
                      boolean autorizadoPublicacao, LocalDate dataAutorizacao) {
        this.texto = texto;
        this.dataPublicacao = dataPublicacao;
        this.status = status;
        this.autorizadoPublicacao = autorizadoPublicacao;
        this.dataAutorizacao = dataAutorizacao;
    }

    public Long getId() { return id; }
    public String getTexto() { return texto; }
    public LocalDate getDataPublicacao() { return dataPublicacao; }
    public String getStatus() { return status; }
    public boolean isAutorizadoPublicacao() { return autorizadoPublicacao; }
    public LocalDate getDataAutorizacao() { return dataAutorizacao; }
    public void setTexto(String texto) { this.texto = texto; }
    public void setDataPublicacao(LocalDate dataPublicacao) { this.dataPublicacao = dataPublicacao; }
    public void setStatus(String status) { this.status = status; }
    public void setAutorizadoPublicacao(boolean autorizadoPublicacao) { this.autorizadoPublicacao = autorizadoPublicacao; }
    public void setDataAutorizacao(LocalDate dataAutorizacao) { this.dataAutorizacao = dataAutorizacao; }
}
