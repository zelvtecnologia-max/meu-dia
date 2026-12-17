package com.example.meu_dia_brumado.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "conteudos_educativos")
public class ConteudoEducativo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String titulo;

    @Column(nullable = false, length = 5000)
    private String texto;

    @Column(nullable = false, length = 120)
    private String categoria;

    @Column(nullable = false, length = 500)
    private String fonte;

    @Column(name = "data_revisao", nullable = false)
    private LocalDate dataRevisao;

    @Column(nullable = false)
    private boolean publicado;

    protected ConteudoEducativo() {
    }

    public ConteudoEducativo(String titulo, String texto, String categoria, String fonte,
                             LocalDate dataRevisao, boolean publicado) {
        this.titulo = titulo;
        this.texto = texto;
        this.categoria = categoria;
        this.fonte = fonte;
        this.dataRevisao = dataRevisao;
        this.publicado = publicado;
    }

    public Long getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getTexto() { return texto; }
    public String getCategoria() { return categoria; }
    public String getFonte() { return fonte; }
    public LocalDate getDataRevisao() { return dataRevisao; }
    public boolean isPublicado() { return publicado; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setTexto(String texto) { this.texto = texto; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public void setFonte(String fonte) { this.fonte = fonte; }
    public void setDataRevisao(LocalDate dataRevisao) { this.dataRevisao = dataRevisao; }
    public void setPublicado(boolean publicado) { this.publicado = publicado; }
}
