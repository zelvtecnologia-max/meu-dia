package com.example.meu_dia_brumado.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "regioes")
public class Regiao {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false, length = 120) private String nome;
    @Column(nullable = false, length = 120) private String municipio;
    protected Regiao() {}
    public Regiao(String nome, String municipio) { this.nome = nome; this.municipio = municipio; }
    public Long getId() { return id; }
    public String getNome() { return nome; }
    public String getMunicipio() { return municipio; }
    public void setNome(String nome) { this.nome = nome; }
    public void setMunicipio(String municipio) { this.municipio = municipio; }
}
