package com.example.meu_dia_brumado.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "instituicoes")
public class Instituicao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 160)
    private String nome;

    @Column(nullable = false, length = 300)
    private String endereco;

    @Column(length = 40)
    private String telefone;

    @Column(name = "horario_atendimento", length = 200)
    private String horarioAtendimento;

    protected Instituicao() {
    }

    public Instituicao(String nome, String endereco, String telefone, String horarioAtendimento) {
        this.nome = nome;
        this.endereco = endereco;
        this.telefone = telefone;
        this.horarioAtendimento = horarioAtendimento;
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public String getEndereco() { return endereco; }
    public String getTelefone() { return telefone; }
    public String getHorarioAtendimento() { return horarioAtendimento; }
    public void setNome(String nome) { this.nome = nome; }
    public void setEndereco(String endereco) { this.endereco = endereco; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    public void setHorarioAtendimento(String horarioAtendimento) { this.horarioAtendimento = horarioAtendimento; }
}
