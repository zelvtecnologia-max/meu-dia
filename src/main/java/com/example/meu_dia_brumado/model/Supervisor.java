package com.example.meu_dia_brumado.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "supervisores")
public class Supervisor {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(name = "usuario_id", nullable = false, unique = true) private Long usuarioId;
    @Column(nullable = false, unique = true, length = 40) private String matricula;
    @Column(length = 120) private String setor;

    protected Supervisor() {}

    public Supervisor(Long usuarioId, String matricula, String setor) {
        this.usuarioId = usuarioId; this.matricula = matricula; this.setor = setor;
    }

    public Long getId() { return id; }
    public Long getUsuarioId() { return usuarioId; }
    public String getMatricula() { return matricula; }
    public String getSetor() { return setor; }
}
