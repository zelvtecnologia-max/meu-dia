package com.example.meu_dia_brumado.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "alertas_medida")
public class AlertaMedida {
    public static final String TIPO_VENCIMENTO = "VENCIMENTO";
    public static final String TIPO_DESCUMPRIMENTO = "DESCUMPRIMENTO";
    public static final String STATUS_ATIVO = "ATIVO";
    public static final String STATUS_TRATADO = "TRATADO";

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(name = "medida_protetiva_id", nullable = false) private Long medidaProtetivaId;
    @Column(name = "data_hora", nullable = false) private LocalDateTime dataHora;
    @Column(nullable = false, length = 40) private String tipo;
    @Column(nullable = false, length = 500) private String mensagem;
    @Column(nullable = false, length = 30) private String status;
    @Column(nullable = false, length = 60) private String referencia;

    protected AlertaMedida() {}

    public AlertaMedida(Long medidaProtetivaId, LocalDateTime dataHora, String tipo, String mensagem,
                        String status, String referencia) {
        this.medidaProtetivaId = medidaProtetivaId; this.dataHora = dataHora;
        this.tipo = tipo; this.mensagem = mensagem; this.status = status; this.referencia = referencia;
    }

    public Long getId() { return id; }
    public Long getMedidaProtetivaId() { return medidaProtetivaId; }
    public LocalDateTime getDataHora() { return dataHora; }
    public String getTipo() { return tipo; }
    public String getMensagem() { return mensagem; }
    public String getStatus() { return status; }
    public String getReferencia() { return referencia; }
    public void setStatus(String status) { this.status = status; }
}
