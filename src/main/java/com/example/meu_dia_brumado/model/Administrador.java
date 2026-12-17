package com.example.meu_dia_brumado.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("ADMINISTRADOR")
public class Administrador extends ProfissionalAutorizado {
    protected Administrador() { }

    public Administrador(String nome, String email, String emailHash, String senhaHash,
                         PerfilAcesso perfil) {
        super(nome, email, emailHash, senhaHash, perfil);
    }

    public boolean podeGerenciarConteudos() { return getPerfil().verificarAcesso("GERENCIAR_CONTEUDOS"); }
    public boolean podeGerenciarDiretorio() { return getPerfil().verificarAcesso("GERENCIAR_DIRETORIO"); }
    public boolean podeGerenciarUsuarios() { return getPerfil().verificarAcesso("GERENCIAR_USUARIOS"); }
    public boolean podeConsultarRelatorios() { return getPerfil().verificarAcesso("CONSULTAR_RELATORIOS"); }
    public boolean podeConsultarAuditoria() { return getPerfil().verificarAcesso("CONSULTAR_AUDITORIA"); }
    public boolean podeGerenciarConfiguracoes() { return getPerfil().verificarAcesso("GERENCIAR_CONFIGURACOES"); }
}
