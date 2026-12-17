package com.example.meu_dia_brumado.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "servicos_atendimento")
public class ServicoAtendimento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "instituicao_id", nullable = false)
    private Long instituicaoId;

    @Column(nullable = false, length = 160)
    private String nome;

    @Column(length = 1000)
    private String descricao;

    @Column(name = "forma_atendimento", length = 300)
    private String formaAtendimento;

    @Column(length = 200)
    private String contato;

    protected ServicoAtendimento() {
    }

    public ServicoAtendimento(Long instituicaoId, String nome, String descricao,
                              String formaAtendimento, String contato) {
        this.instituicaoId = instituicaoId;
        this.nome = nome;
        this.descricao = descricao;
        this.formaAtendimento = formaAtendimento;
        this.contato = contato;
    }

    public Long getId() { return id; }
    public Long getInstituicaoId() { return instituicaoId; }
    public String getNome() { return nome; }
    public String getDescricao() { return descricao; }
    public String getFormaAtendimento() { return formaAtendimento; }
    public String getContato() { return contato; }
    public void setInstituicaoId(Long instituicaoId) { this.instituicaoId = instituicaoId; }
    public void setNome(String nome) { this.nome = nome; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public void setFormaAtendimento(String formaAtendimento) { this.formaAtendimento = formaAtendimento; }
    public void setContato(String contato) { this.contato = contato; }
}
