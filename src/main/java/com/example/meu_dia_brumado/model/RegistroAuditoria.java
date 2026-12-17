package com.example.meu_dia_brumado.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "registros_auditoria")
public class RegistroAuditoria {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(name = "data_hora", nullable = false) private LocalDateTime dataHora;
    @Column(length = 190) private String usuario;
    @Column(nullable = false, length = 10) private String operacao;
    @Column(nullable = false, length = 300) private String recurso;
    @Column(nullable = false) private int resultado;
    protected RegistroAuditoria() {}
    public RegistroAuditoria(LocalDateTime dataHora, String usuario, String operacao, String recurso, int resultado) {
        this.dataHora = dataHora; this.usuario = usuario; this.operacao = operacao;
        this.recurso = recurso; this.resultado = resultado;
    }
    public Long getId() { return id; }
    public LocalDateTime getDataHora() { return dataHora; }
    public String getUsuario() { return usuario; }
    public String getOperacao() { return operacao; }
    public String getRecurso() { return recurso; }
    public int getResultado() { return resultado; }
}
