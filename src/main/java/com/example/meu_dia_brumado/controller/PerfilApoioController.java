package com.example.meu_dia_brumado.controller;

import com.example.meu_dia_brumado.model.ContatoConfianca;
import com.example.meu_dia_brumado.model.InformacaoSeguranca;
import com.example.meu_dia_brumado.service.PerfilApoioService;
import jakarta.servlet.http.HttpServletRequest;
import java.security.Principal;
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
@RequestMapping("/api/apoio")
public class PerfilApoioController {
    private final PerfilApoioService service;
    public PerfilApoioController(PerfilApoioService service) { this.service = service; }

    @PostMapping("/cadastro")
    @ResponseStatus(HttpStatus.CREATED)
    public void cadastrar(@RequestParam String email, @RequestParam String senha) {
        service.cadastrar(email, senha);
    }

    @DeleteMapping("/conta")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluirConta(Principal usuario, HttpServletRequest request) {
        service.excluirConta(usuario.getName());
        jakarta.servlet.http.HttpSession sessao = request.getSession(false);
        if (sessao != null) sessao.invalidate();
    }

    @GetMapping("/contatos")
    public List<ContatoConfianca> listarContatos(Principal usuario) { return service.listarContatos(usuario.getName()); }
    @PostMapping("/contatos")
    @ResponseStatus(HttpStatus.CREATED)
    public ContatoConfianca adicionarContato(Principal usuario, @RequestParam String nome,
                                             @RequestParam String telefone) {
        return service.adicionarContato(usuario.getName(), nome, telefone);
    }
    @PutMapping("/contatos/{id}")
    public ContatoConfianca atualizarContato(Principal usuario, @PathVariable Long id,
            @RequestParam String nome, @RequestParam String telefone) {
        return service.atualizarContato(usuario.getName(), id, nome, telefone);
    }
    @DeleteMapping("/contatos/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removerContato(Principal usuario, @PathVariable Long id) {
        service.removerContato(usuario.getName(), id);
    }

    @GetMapping("/informacoes")
    public List<InformacaoSeguranca> listarInformacoes(Principal usuario) {
        return service.listarInformacoes(usuario.getName());
    }
    @PostMapping("/informacoes")
    @ResponseStatus(HttpStatus.CREATED)
    public InformacaoSeguranca adicionarInformacao(Principal usuario, @RequestParam String titulo,
            @RequestParam String descricao) {
        return service.adicionarInformacao(usuario.getName(), titulo, descricao);
    }
    @PutMapping("/informacoes/{id}")
    public InformacaoSeguranca atualizarInformacao(Principal usuario, @PathVariable Long id,
            @RequestParam String titulo, @RequestParam String descricao) {
        return service.atualizarInformacao(usuario.getName(), id, titulo, descricao);
    }
    @DeleteMapping("/informacoes/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removerInformacao(Principal usuario, @PathVariable Long id) {
        service.removerInformacao(usuario.getName(), id);
    }
}
