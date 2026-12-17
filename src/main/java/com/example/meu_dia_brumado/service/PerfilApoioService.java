package com.example.meu_dia_brumado.service;

import static com.example.meu_dia_brumado.service.Validacao.erro;
import static com.example.meu_dia_brumado.service.Validacao.naoEncontrado;
import static com.example.meu_dia_brumado.service.Validacao.obrigatorio;

import com.example.meu_dia_brumado.model.ContatoConfianca;
import com.example.meu_dia_brumado.model.InformacaoSeguranca;
import com.example.meu_dia_brumado.model.PerfilApoio;
import com.example.meu_dia_brumado.model.SensitiveDataConverter;
import com.example.meu_dia_brumado.model.Usuaria;
import com.example.meu_dia_brumado.repository.ContatoConfiancaRepository;
import com.example.meu_dia_brumado.repository.InformacaoSegurancaRepository;
import com.example.meu_dia_brumado.repository.PerfilApoioRepository;
import com.example.meu_dia_brumado.repository.UsuariaRepository;
import com.example.meu_dia_brumado.repository.UsuarioAdministrativoRepository;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class PerfilApoioService {
    private final UsuariaRepository usuarias;
    private final UsuarioAdministrativoRepository usuariosAdmin;
    private final PerfilApoioRepository perfis;
    private final ContatoConfiancaRepository contatos;
    private final InformacaoSegurancaRepository informacoes;
    private final PasswordEncoder passwordEncoder;

    public PerfilApoioService(UsuariaRepository usuarias, UsuarioAdministrativoRepository usuariosAdmin,
            PerfilApoioRepository perfis, ContatoConfiancaRepository contatos,
            InformacaoSegurancaRepository informacoes, PasswordEncoder passwordEncoder) {
        this.usuarias = usuarias; this.usuariosAdmin = usuariosAdmin; this.perfis = perfis;
        this.contatos = contatos; this.informacoes = informacoes; this.passwordEncoder = passwordEncoder;
    }

    public void cadastrar(String email, String senha) {
        String normalizado = Validacao.email(email);
        Validacao.senha(senha);
        String emailHash = SensitiveDataConverter.fingerprint(normalizado);
        if (usuariosAdmin.existsByEmailHash(emailHash) || usuarias.existsByEmailHash(emailHash)) {
            throw erro(HttpStatus.CONFLICT, "Este e-mail já possui cadastro");
        }
        Usuaria usuaria = usuarias.save(new Usuaria(normalizado, emailHash, passwordEncoder.encode(senha)));
        perfis.save(new PerfilApoio(usuaria, LocalDateTime.now()));
    }

    public void excluirConta(String email) {
        PerfilApoio perfil = perfilDoEmail(email);
        Usuaria usuaria = perfil.getUsuaria();
        contatos.deleteAll(contatos.findByPerfilApoioIdOrderByNomeAsc(perfil.getId()));
        informacoes.deleteAll(informacoes.findByPerfilApoioIdOrderByDataAtualizacaoDesc(perfil.getId()));
        perfis.delete(perfil);
        usuarias.delete(usuaria);
    }

    @Transactional(readOnly = true)
    public List<ContatoConfianca> listarContatos(String email) {
        PerfilApoio perfil = perfilDoEmail(email);
        return contatos.findByPerfilApoioIdOrderByNomeAsc(perfil.getId());
    }

    public ContatoConfianca adicionarContato(String email, String nome, String telefone) {
        PerfilApoio perfil = perfilDoEmail(email);
        ContatoConfianca contato = contatos.save(new ContatoConfianca(perfil.getId(),
                obrigatorio(nome, "nome", Validacao.NOME), obrigatorio(telefone, "telefone", Validacao.TELEFONE)));
        atualizarPerfil(perfil, LocalDateTime.now());
        return contato;
    }

    public ContatoConfianca atualizarContato(String email, Long id, String nome, String telefone) {
        PerfilApoio perfil = perfilDoEmail(email);
        ContatoConfianca contato = contatos.findById(id).filter(c -> c.getPerfilApoioId().equals(perfil.getId()))
                .orElseThrow(() -> naoEncontrado("Contato"));
        contato.setNome(obrigatorio(nome, "nome", Validacao.NOME));
        contato.setTelefone(obrigatorio(telefone, "telefone", Validacao.TELEFONE));
        atualizarPerfil(perfil, LocalDateTime.now());
        return contatos.save(contato);
    }

    public void removerContato(String email, Long id) {
        PerfilApoio perfil = perfilDoEmail(email);
        ContatoConfianca contato = contatos.findById(id).filter(c -> c.getPerfilApoioId().equals(perfil.getId()))
                .orElseThrow(() -> naoEncontrado("Contato"));
        contatos.delete(contato);
        atualizarPerfil(perfil, LocalDateTime.now());
    }

    @Transactional(readOnly = true)
    public List<InformacaoSeguranca> listarInformacoes(String email) {
        PerfilApoio perfil = perfilDoEmail(email);
        return informacoes.findByPerfilApoioIdOrderByDataAtualizacaoDesc(perfil.getId());
    }

    public InformacaoSeguranca adicionarInformacao(String email, String titulo, String descricao) {
        PerfilApoio perfil = perfilDoEmail(email);
        LocalDateTime agora = LocalDateTime.now();
        InformacaoSeguranca info = informacoes.save(new InformacaoSeguranca(perfil.getId(),
                obrigatorio(titulo, "título", Validacao.TITULO),
                obrigatorio(descricao, "descrição", Validacao.TEXTO_LONGO), agora));
        atualizarPerfil(perfil, agora);
        return info;
    }

    public InformacaoSeguranca atualizarInformacao(String email, Long id, String titulo, String descricao) {
        PerfilApoio perfil = perfilDoEmail(email);
        InformacaoSeguranca info = informacoes.findById(id).filter(i -> i.getPerfilApoioId().equals(perfil.getId()))
                .orElseThrow(() -> naoEncontrado("Informação"));
        LocalDateTime agora = LocalDateTime.now();
        info.setTitulo(obrigatorio(titulo, "título", Validacao.TITULO));
        info.setDescricao(obrigatorio(descricao, "descrição", Validacao.TEXTO_LONGO));
        info.setDataAtualizacao(agora);
        atualizarPerfil(perfil, agora);
        return informacoes.save(info);
    }

    public void removerInformacao(String email, Long id) {
        PerfilApoio perfil = perfilDoEmail(email);
        InformacaoSeguranca info = informacoes.findById(id).filter(i -> i.getPerfilApoioId().equals(perfil.getId()))
                .orElseThrow(() -> naoEncontrado("Informação"));
        informacoes.delete(info);
        atualizarPerfil(perfil, LocalDateTime.now());
    }

    private void atualizarPerfil(PerfilApoio perfil, LocalDateTime momento) {
        perfil.setDataAtualizacao(momento);
        perfis.save(perfil);
    }

    private PerfilApoio perfilDoEmail(String email) {
        String emailHash = SensitiveDataConverter.fingerprint(email.trim().toLowerCase(java.util.Locale.ROOT));
        Usuaria usuaria = usuarias.findByEmailHash(emailHash)
                .orElseThrow(() -> naoEncontrado("Perfil de apoio"));
        return perfis.findByUsuariaId(usuaria.getId()).orElseThrow(() -> naoEncontrado("Perfil de apoio"));
    }
}
