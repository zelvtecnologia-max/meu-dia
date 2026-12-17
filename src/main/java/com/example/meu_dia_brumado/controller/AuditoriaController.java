package com.example.meu_dia_brumado.controller;

import com.example.meu_dia_brumado.model.RegistroAuditoria;
import com.example.meu_dia_brumado.repository.RegistroAuditoriaRepository;
import com.example.meu_dia_brumado.repository.UsuarioAdministrativoRepository;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/auditoria")
public class AuditoriaController {
    public record RegistroVisivel(Long id, LocalDateTime dataHora, String responsavel, String operacao,
                                  String recurso, int resultado) {}

    private final RegistroAuditoriaRepository repository;
    private final UsuarioAdministrativoRepository usuarios;

    public AuditoriaController(RegistroAuditoriaRepository repository, UsuarioAdministrativoRepository usuarios) {
        this.repository = repository;
        this.usuarios = usuarios;
    }

    @GetMapping
    public List<RegistroVisivel> consultar() {
        Map<String, String> nomes = new HashMap<>();
        usuarios.findAll().forEach(u -> nomes.put(u.getEmailHash(), u.getNome()));
        return repository.findTop500ByOrderByDataHoraDesc().stream()
                .map(r -> new RegistroVisivel(r.getId(), r.getDataHora(), responsavel(r, nomes),
                        r.getOperacao(), r.getRecurso(), r.getResultado()))
                .toList();
    }

    private static String responsavel(RegistroAuditoria registro, Map<String, String> nomes) {
        String usuario = registro.getUsuario();
        if (usuario == null || "ANONIMO".equals(usuario)) return "Anônimo";
        return nomes.getOrDefault(usuario, "Usuário removido ou não identificado");
    }
}
