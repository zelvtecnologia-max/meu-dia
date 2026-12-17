package com.example.meu_dia_brumado.controller;

import com.example.meu_dia_brumado.service.UsuarioAdministrativoService;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/usuarios")
public class UsuarioAdministrativoController {
    private final UsuarioAdministrativoService usuarioService;

    public UsuarioAdministrativoController(UsuarioAdministrativoService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public List<Map<String, Object>> listar() { return usuarioService.listar(); }

    @PostMapping(consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, Object> cadastrar(
            @RequestParam String nome,
            @RequestParam String email,
            @RequestParam String senha,
            @RequestParam String perfil) {
        return usuarioService.cadastrar(nome, email, senha, perfil);
    }

    @PutMapping("/{id}")
    public Map<String, Object> atualizar(@PathVariable Long id, @RequestParam String nome,
            @RequestParam String perfil, @RequestParam(defaultValue = "true") boolean ativo) {
        return usuarioService.atualizar(id, nome, perfil, ativo);
    }

    @PutMapping("/{id}/senha")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void redefinirSenha(@PathVariable Long id, @RequestParam String novaSenha) {
        usuarioService.redefinirSenha(id, novaSenha);
    }
}
