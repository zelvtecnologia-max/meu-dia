package com.example.meu_dia_brumado.service;

import static com.example.meu_dia_brumado.service.Validacao.erro;
import static com.example.meu_dia_brumado.service.Validacao.naoEncontrado;

import com.example.meu_dia_brumado.model.ConfiguracaoPrivacidade;
import com.example.meu_dia_brumado.repository.ConfiguracaoPrivacidadeRepository;
import java.time.LocalDate;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ConfiguracaoPrivacidadeService {
    private final ConfiguracaoPrivacidadeRepository repository;

    public ConfiguracaoPrivacidadeService(ConfiguracaoPrivacidadeRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<ConfiguracaoPrivacidade> listar() { return repository.findAll(); }

    public ConfiguracaoPrivacidade criar(String nome, String valor, boolean notificacoesDiscretas, String preferencias) {
        String n = Validacao.obrigatorio(nome, "nome", 120);
        if (repository.findByNome(n).isPresent()) throw erro(HttpStatus.CONFLICT, "Já existe uma configuração com este nome");
        return repository.save(new ConfiguracaoPrivacidade(n, Validacao.obrigatorio(valor, "valor", Validacao.TEXTO_CURTO),
                LocalDate.now(), notificacoesDiscretas, Validacao.opcional(preferencias, "preferências", 300)));
    }

    public ConfiguracaoPrivacidade atualizar(Long id, String valor, boolean notificacoesDiscretas, String preferencias) {
        ConfiguracaoPrivacidade item = repository.findById(id).orElseThrow(() -> naoEncontrado("Configuração"));
        item.atualizar(Validacao.obrigatorio(valor, "valor", Validacao.TEXTO_CURTO), LocalDate.now(),
                notificacoesDiscretas, Validacao.opcional(preferencias, "preferências", 300));
        return repository.save(item);
    }
}
