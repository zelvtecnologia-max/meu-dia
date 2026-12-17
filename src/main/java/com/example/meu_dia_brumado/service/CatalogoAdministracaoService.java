package com.example.meu_dia_brumado.service;

import static com.example.meu_dia_brumado.service.Validacao.erro;
import static com.example.meu_dia_brumado.service.Validacao.naoEncontrado;
import static com.example.meu_dia_brumado.service.Validacao.obrigatorio;
import static com.example.meu_dia_brumado.service.Validacao.opcional;

import com.example.meu_dia_brumado.model.ConteudoEducativo;
import com.example.meu_dia_brumado.model.Instituicao;
import com.example.meu_dia_brumado.model.ServicoAtendimento;
import com.example.meu_dia_brumado.model.Testemunho;
import com.example.meu_dia_brumado.repository.ConteudoEducativoRepository;
import com.example.meu_dia_brumado.repository.InstituicaoRepository;
import com.example.meu_dia_brumado.repository.ServicoAtendimentoRepository;
import com.example.meu_dia_brumado.repository.TestemunhoRepository;
import java.time.LocalDate;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CatalogoAdministracaoService {
    private static final List<String> STATUS_TESTEMUNHO = List.of("RASCUNHO", "PUBLICADO", "REMOVIDO");

    private final InstituicaoRepository instituicoes;
    private final ServicoAtendimentoRepository servicos;
    private final ConteudoEducativoRepository conteudos;
    private final TestemunhoRepository testemunhos;

    public CatalogoAdministracaoService(
            InstituicaoRepository instituicoes,
            ServicoAtendimentoRepository servicos,
            ConteudoEducativoRepository conteudos,
            TestemunhoRepository testemunhos) {
        this.instituicoes = instituicoes;
        this.servicos = servicos;
        this.conteudos = conteudos;
        this.testemunhos = testemunhos;
    }


    public Instituicao salvarInstituicao(String nome, String endereco, String telefone, String horario) {
        return instituicoes.save(new Instituicao(obrigatorio(nome, "nome", 160), obrigatorio(endereco, "endereço", 300),
                opcional(telefone, "telefone", 40), opcional(horario, "horário de atendimento", 200)));
    }

    @Transactional(readOnly = true)
    public List<Instituicao> listarInstituicoes() { return instituicoes.findAll(); }

    @Transactional(readOnly = true)
    public List<ServicoAtendimento> listarServicos(Long instituicaoId) {
        validarInstituicao(instituicaoId);
        return servicos.findByInstituicaoIdOrderByNomeAsc(instituicaoId);
    }

    public Instituicao atualizarInstituicao(Long id, String nome, String endereco, String telefone, String horario) {
        Instituicao item = instituicoes.findById(id).orElseThrow(() -> naoEncontrado("Instituição"));
        item.setNome(obrigatorio(nome, "nome", 160));
        item.setEndereco(obrigatorio(endereco, "endereço", 300));
        item.setTelefone(opcional(telefone, "telefone", 40));
        item.setHorarioAtendimento(opcional(horario, "horário de atendimento", 200));
        return instituicoes.save(item);
    }

    public void removerInstituicao(Long id) {
        validarInstituicao(id);
        servicos.deleteAll(servicos.findByInstituicaoIdOrderByNomeAsc(id));
        instituicoes.deleteById(id);
    }

    public ServicoAtendimento salvarServico(Long instituicaoId, String nome, String descricao,
                                            String forma, String contato) {
        validarInstituicao(instituicaoId);
        return servicos.save(new ServicoAtendimento(instituicaoId, obrigatorio(nome, "nome", 160),
                opcional(descricao, "descrição", 1000), opcional(forma, "forma de atendimento", 300),
                opcional(contato, "contato", 200)));
    }

    public ServicoAtendimento atualizarServico(Long instituicaoId, Long id, String nome,
                                               String descricao, String forma, String contato) {
        validarInstituicao(instituicaoId);
        ServicoAtendimento item = servicoDaInstituicao(instituicaoId, id);
        item.setNome(obrigatorio(nome, "nome", 160));
        item.setDescricao(opcional(descricao, "descrição", 1000));
        item.setFormaAtendimento(opcional(forma, "forma de atendimento", 300));
        item.setContato(opcional(contato, "contato", 200));
        return servicos.save(item);
    }

    public void removerServico(Long instituicaoId, Long id) {
        servicos.delete(servicoDaInstituicao(instituicaoId, id));
    }

    private ServicoAtendimento servicoDaInstituicao(Long instituicaoId, Long id) {
        ServicoAtendimento item = servicos.findById(id).orElseThrow(() -> naoEncontrado("Serviço"));
        if (!item.getInstituicaoId().equals(instituicaoId)) throw naoEncontrado("Serviço");
        return item;
    }


    @Transactional(readOnly = true)
    public List<ConteudoEducativo> listarTodosConteudos() { return conteudos.findAll(); }

    public ConteudoEducativo salvarConteudo(String titulo, String texto, String categoria,
                                            String fonte, LocalDate revisao, boolean publicado) {
        return conteudos.save(new ConteudoEducativo(obrigatorio(titulo, "título", 200),
                obrigatorio(texto, "texto", Validacao.TEXTO_LONGO), obrigatorio(categoria, "categoria", 120),
                obrigatorio(fonte, "fonte", 500), revisao == null ? LocalDate.now() : revisao, publicado));
    }

    public ConteudoEducativo atualizarConteudo(Long id, String titulo, String texto, String categoria,
                                               String fonte, LocalDate revisao, boolean publicado) {
        ConteudoEducativo item = conteudos.findById(id).orElseThrow(() -> naoEncontrado("Conteúdo"));
        item.setTitulo(obrigatorio(titulo, "título", 200));
        item.setTexto(obrigatorio(texto, "texto", Validacao.TEXTO_LONGO));
        item.setCategoria(obrigatorio(categoria, "categoria", 120));
        item.setFonte(obrigatorio(fonte, "fonte", 500));
        item.setDataRevisao(revisao == null ? LocalDate.now() : revisao);
        item.setPublicado(publicado);
        return conteudos.save(item);
    }

    public void removerConteudo(Long id) {
        if (!conteudos.existsById(id)) throw naoEncontrado("Conteúdo");
        conteudos.deleteById(id);
    }


    @Transactional(readOnly = true)
    public List<Testemunho> listarTodosTestemunhos() { return testemunhos.findAll(); }

    public Testemunho salvarTestemunho(String texto, String status, boolean autorizado, LocalDate dataAutorizacao) {
        validarAutorizacao(status, autorizado, dataAutorizacao);
        LocalDate publicacao = "PUBLICADO".equals(status) ? LocalDate.now() : null;
        return testemunhos.save(new Testemunho(obrigatorio(texto, "texto", Validacao.TEXTO_LONGO), publicacao, status,
                autorizado, dataAutorizacao));
    }

    public Testemunho atualizarTestemunho(Long id, String texto, String status,
                                          boolean autorizado, LocalDate dataAutorizacao) {
        validarAutorizacao(status, autorizado, dataAutorizacao);
        Testemunho item = testemunhos.findById(id).orElseThrow(() -> naoEncontrado("Testemunho"));
        item.setTexto(obrigatorio(texto, "texto", Validacao.TEXTO_LONGO));
        item.setStatus(status);
        item.setAutorizadoPublicacao(autorizado);
        item.setDataAutorizacao(dataAutorizacao);
        if ("PUBLICADO".equals(status)) {
            if (item.getDataPublicacao() == null) item.setDataPublicacao(LocalDate.now());
        } else {
            item.setDataPublicacao(null);
        }
        return testemunhos.save(item);
    }

    public void removerTestemunho(Long id) {
        if (!testemunhos.existsById(id)) throw naoEncontrado("Testemunho");
        testemunhos.deleteById(id);
    }

    private void validarInstituicao(Long id) {
        if (id == null || !instituicoes.existsById(id)) throw naoEncontrado("Instituição");
    }

    private void validarAutorizacao(String status, boolean autorizado, LocalDate data) {
        if (status == null || !STATUS_TESTEMUNHO.contains(status)) {
            throw erro(HttpStatus.BAD_REQUEST, "Status de testemunho inválido: use RASCUNHO, PUBLICADO ou REMOVIDO");
        }
        if ("PUBLICADO".equals(status)) {
            if (!autorizado || data == null) {
                throw erro(HttpStatus.BAD_REQUEST, "Publicação exige autorização confirmada e data de autorização");
            }
            if (data.isAfter(LocalDate.now())) {
                throw erro(HttpStatus.BAD_REQUEST, "A data de autorização não pode estar no futuro");
            }
        }
    }
}
