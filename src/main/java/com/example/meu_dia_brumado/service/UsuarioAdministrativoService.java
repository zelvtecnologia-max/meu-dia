package com.example.meu_dia_brumado.service;

import static com.example.meu_dia_brumado.service.Validacao.erro;
import static com.example.meu_dia_brumado.service.Validacao.naoEncontrado;

import com.example.meu_dia_brumado.model.Administrador;
import com.example.meu_dia_brumado.model.PerfilAcesso;
import com.example.meu_dia_brumado.model.ProfissionalAutorizado;
import com.example.meu_dia_brumado.model.SensitiveDataConverter;
import com.example.meu_dia_brumado.model.UsuarioAdministrativo;
import com.example.meu_dia_brumado.model.Usuaria;
import com.example.meu_dia_brumado.repository.PerfilAcessoRepository;
import com.example.meu_dia_brumado.repository.UsuariaRepository;
import com.example.meu_dia_brumado.repository.UsuarioAdministrativoRepository;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UsuarioAdministrativoService implements UserDetailsService {
    private final UsuarioAdministrativoRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final UsuariaRepository usuarias;
    private final PerfilAcessoRepository perfis;

    public UsuarioAdministrativoService(UsuarioAdministrativoRepository repository,
            PasswordEncoder passwordEncoder, UsuariaRepository usuarias, PerfilAcessoRepository perfis) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.usuarias = usuarias;
        this.perfis = perfis;
    }

    public Map<String, Object> cadastrar(String nome, String email, String senha, String nomePerfil) {
        String nomeNormalizado = Validacao.obrigatorio(nome, "nome", Validacao.NOME);
        String emailNormalizado = Validacao.email(email);
        Validacao.senha(senha);
        PerfilAcesso perfil = buscarPerfil(nomePerfil);
        String emailHash = SensitiveDataConverter.fingerprint(emailNormalizado);
        if (repository.existsByEmailHash(emailHash) || usuarias.existsByEmailHash(emailHash)) {
            throw erro(HttpStatus.CONFLICT, "Já existe um usuário com este e-mail");
        }
        UsuarioAdministrativo conta = novaConta(nomeNormalizado, emailNormalizado, emailHash,
                passwordEncoder.encode(senha), perfil);
        return resumo(repository.save(conta));
    }

    @Transactional(readOnly = true)
    public List<Map<String, Object>> listar() {
        return repository.findAll().stream().map(UsuarioAdministrativoService::resumo).toList();
    }

    public Map<String, Object> atualizar(Long id, String nome, String nomePerfil, boolean ativo) {
        UsuarioAdministrativo usuario = repository.findById(id).orElseThrow(() -> naoEncontrado("Usuário"));
        PerfilAcesso perfil = buscarPerfil(nomePerfil);
        boolean classeAdministrador = usuario instanceof Administrador;
        boolean perfilAdministrador = "ADMINISTRADOR".equals(perfil.getNome());
        if (classeAdministrador != perfilAdministrador) {
            throw erro(HttpStatus.CONFLICT,
                    "Não é possível converter a classe da conta ao trocar entre ADMINISTRADOR e perfil profissional");
        }
        boolean eraAdminAtivo = "ADMINISTRADOR".equals(usuario.getPerfil().getNome()) && usuario.isAtivo();
        boolean continuaAdminAtivo = "ADMINISTRADOR".equals(perfil.getNome()) && ativo;
        if (eraAdminAtivo && !continuaAdminAtivo
                && repository.countByPerfil_NomeAndAtivoTrue("ADMINISTRADOR") <= 1) {
            throw erro(HttpStatus.CONFLICT, "É necessário manter pelo menos um administrador ativo");
        }
        usuario.setNome(Validacao.obrigatorio(nome, "nome", Validacao.NOME));
        usuario.setPerfil(perfil);
        usuario.setAtivo(ativo);
        return resumo(repository.save(usuario));
    }

    public void redefinirSenha(Long id, String novaSenha) {
        UsuarioAdministrativo usuario = repository.findById(id).orElseThrow(() -> naoEncontrado("Usuário"));
        Validacao.senha(novaSenha);
        usuario.setSenhaHash(passwordEncoder.encode(novaSenha));
        repository.save(usuario);
    }

    private PerfilAcesso buscarPerfil(String nome) {
        if (nome == null || nome.isBlank()) throw erro(HttpStatus.BAD_REQUEST, "Informe o perfil do usuário");
        return perfis.findByNomeIgnoreCase(nome.trim())
                .orElseThrow(() -> erro(HttpStatus.BAD_REQUEST, "Perfil de acesso inválido"));
    }

    private static UsuarioAdministrativo novaConta(String nome, String email, String emailHash,
            String senhaHash, PerfilAcesso perfil) {
        if ("ADMINISTRADOR".equals(perfil.getNome())) {
            return new Administrador(nome, email, emailHash, senhaHash, perfil);
        }
        return new ProfissionalAutorizado(nome, email, emailHash, senhaHash, perfil);
    }

    private static Map<String, Object> resumo(UsuarioAdministrativo u) {
        return Map.of("id", u.getId(), "nome", u.getNome(), "email", u.getEmail(),
                "perfil", u.getPerfil().getNome(), "ativo", u.isAtivo());
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        String hash = SensitiveDataConverter.fingerprint(email.trim().toLowerCase(Locale.ROOT));
        var usuario = repository.findByEmailHash(hash);
        if (usuario.isPresent()) {
            UsuarioAdministrativo conta = usuario.get();
            List<GrantedAuthority> authorities = new ArrayList<>();
            authorities.add(new SimpleGrantedAuthority("ROLE_" + conta.getPerfil().getNome()));
            conta.getPerfil().getPermissoes().stream()
                    .map(permissao -> new SimpleGrantedAuthority(permissao.getNome()))
                    .forEach(authorities::add);
            return User.withUsername(conta.getEmail()).password(conta.getSenhaHash())
                    .disabled(!conta.podeAutenticar()).authorities(authorities).build();
        }
        Usuaria usuaria = usuarias.findByEmailHash(hash)
                .orElseThrow(() -> new UsernameNotFoundException("Credenciais inválidas"));
        return User.withUsername(usuaria.getEmail()).password(usuaria.getSenhaHash())
                .disabled(!usuaria.isAtivo()).roles("USUARIA").build();
    }

    @Bean
    ApplicationRunner criarAdministradorInicial(
            @Value("${app.bootstrap-admin.nome:Administrador inicial}") String nome,
            @Value("${app.bootstrap-admin.email:}") String emailConfigurado,
            @Value("${app.bootstrap-admin.password:}") String senha) {
        return args -> {
            String email = emailConfigurado.trim().toLowerCase(Locale.ROOT);
            if (email.isEmpty() && senha.isEmpty()) return;
            if (email.isEmpty() || senha.length() < 12 || senha.getBytes(StandardCharsets.UTF_8).length > 72) {
                throw new IllegalStateException("Configure e-mail e senha inicial; a senha deve ter entre 12 e 72 bytes.");
            }
            String hash = SensitiveDataConverter.fingerprint(email);
            if (repository.existsByEmailHash(hash)) return;
            if (usuarias.existsByEmailHash(hash)) {
                throw new IllegalStateException("O e-mail inicial já pertence a uma usuária.");
            }
            PerfilAcesso perfil = perfis.findByNomeIgnoreCase("ADMINISTRADOR")
                    .orElseThrow(() -> new IllegalStateException("Perfil ADMINISTRADOR não foi inicializado."));
            repository.save(new Administrador(nome, email, hash, passwordEncoder.encode(senha), perfil));
        };
    }
}
