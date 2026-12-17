package com.example.meu_dia_brumado.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "perfis_acesso")
public class PerfilAcesso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 40)
    private String nome;

    @Column(nullable = false, length = 300)
    private String descricao;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "perfil_acesso_permissoes",
            joinColumns = @JoinColumn(name = "perfil_acesso_id"),
            inverseJoinColumns = @JoinColumn(name = "permissao_id"))
    private Set<Permissao> permissoes = new HashSet<>();

    protected PerfilAcesso() { }

    public PerfilAcesso(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
    }

    public boolean verificarAcesso(String nomePermissao) {
        return permissoes.stream().anyMatch(permissao -> permissao.verificarAcesso(nomePermissao));
    }

    public void definirPermissoes(Set<Permissao> permissoes) {
        this.permissoes = permissoes == null ? new HashSet<>() : new HashSet<>(permissoes);
    }

    public void atualizarPerfil(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public String getDescricao() { return descricao; }
    public Set<Permissao> getPermissoes() { return Set.copyOf(permissoes); }
}
