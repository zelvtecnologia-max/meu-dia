package com.example.meu_dia_brumado.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "usuarias")
public class Usuaria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Convert(converter = SensitiveDataConverter.class)
    @Column(nullable = false, length = 1200)
    private String email;

    @Column(name = "email_hash", nullable = false, unique = true, length = 64)
    private String emailHash;

    @Column(name = "senha_hash", nullable = false, length = 100)
    private String senhaHash;

    @Column(nullable = false)
    private boolean ativo;

    @OneToOne(mappedBy = "usuaria")
    private PerfilApoio perfilApoio;

    protected Usuaria() {
    }

    public Usuaria(String email, String emailHash, String senhaHash) {
        this.email = email;
        this.emailHash = emailHash;
        this.senhaHash = senhaHash;
        this.ativo = true;
    }

    public Long getId() { return id; }
    public String getEmail() { return email; }
    public String getSenhaHash() { return senhaHash; }
    public boolean isAtivo() { return ativo; }
    public PerfilApoio getPerfilApoio() { return perfilApoio; }
}
