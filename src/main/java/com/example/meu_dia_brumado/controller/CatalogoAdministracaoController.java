package com.example.meu_dia_brumado.controller;

import com.example.meu_dia_brumado.model.ConteudoEducativo;
import com.example.meu_dia_brumado.model.Instituicao;
import com.example.meu_dia_brumado.model.ServicoAtendimento;
import com.example.meu_dia_brumado.model.Testemunho;
import com.example.meu_dia_brumado.service.CatalogoAdministracaoService;
import java.time.LocalDate;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
public class CatalogoAdministracaoController {

    private final CatalogoAdministracaoService service;

    public CatalogoAdministracaoController(CatalogoAdministracaoService service) {
        this.service = service;
    }

    @GetMapping("/instituicoes")
    public List<Instituicao> listarInstituicoes() { return service.listarInstituicoes(); }
    @GetMapping("/instituicoes/{instituicaoId}/servicos")
    public List<ServicoAtendimento> listarServicos(@PathVariable Long instituicaoId) {
        return service.listarServicos(instituicaoId);
    }
    @GetMapping("/conteudos/educativos")
    public List<ConteudoEducativo> listarTodosConteudos() { return service.listarTodosConteudos(); }
    @GetMapping("/conteudos/testemunhos")
    public List<Testemunho> listarTodosTestemunhos() { return service.listarTodosTestemunhos(); }

    @PostMapping("/instituicoes")
    @ResponseStatus(HttpStatus.CREATED)
    public Instituicao criarInstituicao(@RequestParam String nome, @RequestParam String endereco,
                                       @RequestParam(required = false) String telefone,
                                       @RequestParam(required = false) String horarioAtendimento) {
        return service.salvarInstituicao(nome, endereco, telefone, horarioAtendimento);
    }

    @PutMapping("/instituicoes/{id}")
    public Instituicao atualizarInstituicao(@PathVariable Long id, @RequestParam String nome,
                                            @RequestParam String endereco,
                                            @RequestParam(required = false) String telefone,
                                            @RequestParam(required = false) String horarioAtendimento) {
        return service.atualizarInstituicao(id, nome, endereco, telefone, horarioAtendimento);
    }

    @DeleteMapping("/instituicoes/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removerInstituicao(@PathVariable Long id) { service.removerInstituicao(id); }

    @PostMapping("/instituicoes/{instituicaoId}/servicos")
    @ResponseStatus(HttpStatus.CREATED)
    public ServicoAtendimento criarServico(@PathVariable Long instituicaoId, @RequestParam String nome,
                                           @RequestParam(required = false) String descricao,
                                           @RequestParam(required = false) String formaAtendimento,
                                           @RequestParam(required = false) String contato) {
        return service.salvarServico(instituicaoId, nome, descricao, formaAtendimento, contato);
    }

    @PutMapping("/instituicoes/{instituicaoId}/servicos/{id}")
    public ServicoAtendimento atualizarServico(@PathVariable Long instituicaoId, @PathVariable Long id,
                                               @RequestParam String nome,
                                               @RequestParam(required = false) String descricao,
                                               @RequestParam(required = false) String formaAtendimento,
                                               @RequestParam(required = false) String contato) {
        return service.atualizarServico(instituicaoId, id, nome, descricao, formaAtendimento, contato);
    }

    @DeleteMapping("/instituicoes/{instituicaoId}/servicos/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removerServico(@PathVariable Long instituicaoId, @PathVariable Long id) {
        service.removerServico(instituicaoId, id);
    }

    @PostMapping("/conteudos/educativos")
    @ResponseStatus(HttpStatus.CREATED)
    public ConteudoEducativo criarConteudo(@RequestParam String titulo, @RequestParam String texto,
                                          @RequestParam String categoria, @RequestParam String fonte,
                                          @RequestParam(required = false) LocalDate dataRevisao,
                                          @RequestParam(defaultValue = "false") boolean publicado) {
        return service.salvarConteudo(titulo, texto, categoria, fonte, dataRevisao, publicado);
    }

    @PutMapping("/conteudos/educativos/{id}")
    public ConteudoEducativo atualizarConteudo(@PathVariable Long id, @RequestParam String titulo,
                                               @RequestParam String texto, @RequestParam String categoria,
                                               @RequestParam String fonte,
                                               @RequestParam(required = false) LocalDate dataRevisao,
                                               @RequestParam(defaultValue = "false") boolean publicado) {
        return service.atualizarConteudo(id, titulo, texto, categoria, fonte, dataRevisao, publicado);
    }

    @DeleteMapping("/conteudos/educativos/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removerConteudo(@PathVariable Long id) { service.removerConteudo(id); }

    @PostMapping("/conteudos/testemunhos")
    @ResponseStatus(HttpStatus.CREATED)
    public Testemunho criarTestemunho(@RequestParam String texto, @RequestParam String status,
                                      @RequestParam(defaultValue = "false") boolean autorizadoPublicacao,
                                      @RequestParam(required = false) LocalDate dataAutorizacao) {
        return service.salvarTestemunho(texto, status, autorizadoPublicacao, dataAutorizacao);
    }

    @PutMapping("/conteudos/testemunhos/{id}")
    public Testemunho atualizarTestemunho(@PathVariable Long id, @RequestParam String texto,
                                          @RequestParam String status,
                                          @RequestParam(defaultValue = "false") boolean autorizadoPublicacao,
                                          @RequestParam(required = false) LocalDate dataAutorizacao) {
        return service.atualizarTestemunho(id, texto, status, autorizadoPublicacao, dataAutorizacao);
    }

    @DeleteMapping("/conteudos/testemunhos/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removerTestemunho(@PathVariable Long id) { service.removerTestemunho(id); }
}
