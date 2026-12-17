package com.example.meu_dia_brumado.model;

import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "contatos_confianca")
public class ContatoConfianca {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "perfil_apoio_id", nullable = false)
    private Long perfilApoioId;

    @Convert(converter = SensitiveDataConverter.class)
    @Column(nullable = false, length = 900)
    private String nome;

    @Convert(converter = SensitiveDataConverter.class)
    @Column(nullable = false, length = 200)
    private String telefone;

    protected ContatoConfianca() {
    }

    public ContatoConfianca(Long perfilApoioId, String nome, String telefone) {
        this.perfilApoioId = perfilApoioId;
        this.nome = nome;
        this.telefone = telefone;
    }

    public Long getId() { return id; }
    public Long getPerfilApoioId() { return perfilApoioId; }
    public String getNome() { return nome; }
    public String getTelefone() { return telefone; }
    public void setNome(String nome) { this.nome = nome; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
}
