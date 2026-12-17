package com.example.meu_dia_brumado.model;

import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "agressores")
public class Agressor {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Convert(converter = SensitiveDataConverter.class)
    @Column(nullable = false, length = 900) private String nome;
    @Convert(converter = SensitiveDataConverter.class)
    @Column(length = 80) private String cpf;
    @Convert(converter = SensitiveDataConverter.class)
    @Column(length = 1800) private String endereco;
    @Convert(converter = SensitiveDataConverter.class)
    @Column(length = 200) private String telefone;
    protected Agressor() {}
    public Agressor(String nome, String cpf, String endereco, String telefone) {
        this.nome = nome; this.cpf = cpf; this.endereco = endereco; this.telefone = telefone;
    }
    public Long getId() { return id; }
    public String getNome() { return nome; }
    public String getCpf() { return cpf; }
    public String getEndereco() { return endereco; }
    public String getTelefone() { return telefone; }
    public void setNome(String nome) { this.nome = nome; }
    public void setCpf(String cpf) { this.cpf = cpf; }
    public void setEndereco(String endereco) { this.endereco = endereco; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
}
