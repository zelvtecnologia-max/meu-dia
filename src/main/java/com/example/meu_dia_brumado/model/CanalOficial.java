package com.example.meu_dia_brumado.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "canais_oficiais")
public class CanalOficial {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String nome;

    @Column(nullable = false, unique = true, length = 40)
    private String numero;

    @Column(nullable = false, length = 500)
    private String finalidade;

    protected CanalOficial() {
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public String getNumero() { return numero; }
    public String getFinalidade() { return finalidade; }
}
