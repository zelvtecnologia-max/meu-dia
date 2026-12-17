package com.example.meu_dia_brumado.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import java.util.Set;

@Entity
@DiscriminatorValue("PROFISSIONAL")
public class ProfissionalAutorizado extends UsuarioAdministrativo {
    protected ProfissionalAutorizado() { }

    public ProfissionalAutorizado(String nome, String email, String emailHash, String senhaHash,
                                  PerfilAcesso perfil) {
        super(nome, email, emailHash, senhaHash, perfil);
    }

    public Set<String> consultarFuncoesPermitidas() {
        return getPerfil().getPermissoes().stream().map(Permissao::getNome).collect(java.util.stream.Collectors.toUnmodifiableSet());
    }
}
