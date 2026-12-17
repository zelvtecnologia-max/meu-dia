package com.example.meu_dia_brumado.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "agentes")
public class Agente {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(name = "usuario_id", nullable = false, unique = true) private Long usuarioId;
    @Column(nullable = false, unique = true, length = 40) private String matricula;
    @Column(length = 120) private String posto;
    @Column(length = 40) private String contato;
    protected Agente() {}
    public Agente(Long usuarioId, String matricula, String posto, String contato) {
        this.usuarioId = usuarioId; this.matricula = matricula; this.posto = posto; this.contato = contato;
    }
    public Long getId() { return id; }
    public Long getUsuarioId() { return usuarioId; }
    public String getMatricula() { return matricula; }
    public String getPosto() { return posto; }
    public String getContato() { return contato; }
}
