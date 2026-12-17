package com.example.meu_dia_brumado.service;

import com.example.meu_dia_brumado.model.RegistroAuditoria;
import com.example.meu_dia_brumado.model.SensitiveDataConverter;
import com.example.meu_dia_brumado.repository.RegistroAuditoriaRepository;
import com.example.meu_dia_brumado.repository.UsuarioAdministrativoRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.time.LocalDateTime;
import java.util.Locale;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.event.EventListener;
import org.springframework.security.authentication.event.AbstractAuthenticationFailureEvent;
import org.springframework.security.authentication.event.AuthenticationSuccessEvent;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Component
@Configuration
public class AuditoriaInterceptor implements HandlerInterceptor, WebMvcConfigurer {
    private final RegistroAuditoriaRepository repository;
    private final UsuarioAdministrativoRepository usuarios;

    public AuditoriaInterceptor(RegistroAuditoriaRepository repository, UsuarioAdministrativoRepository usuarios) {
        this.repository = repository;
        this.usuarios = usuarios;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(this).addPathPatterns("/api/admin/**", "/api/gestao/**", "/api/operacao/**");
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response,
                                Object handler, Exception exception) {
        String usuario = request.getUserPrincipal() == null ? "ANONIMO"
                : hashDe(request.getUserPrincipal().getName());
        String recurso = request.getRequestURI();
        if (recurso.length() > 300) recurso = recurso.substring(0, 300);
        int resultado = response.getStatus();
        if (exception != null && resultado < 400) resultado = 500;
        repository.save(new RegistroAuditoria(LocalDateTime.now(), usuario,
                request.getMethod(), recurso, resultado));
    }

    @EventListener
    public void registrarFalhaDeLogin(AbstractAuthenticationFailureEvent evento) {
        String hash = hashDe(evento.getAuthentication().getName());
        if (usuarios.existsByEmailHash(hash)) registrarLogin(hash, 401);
    }

    @EventListener
    public void registrarLogin(AuthenticationSuccessEvent evento) {
        boolean usuaria = evento.getAuthentication().getAuthorities().stream()
                .anyMatch(a -> "ROLE_USUARIA".equals(a.getAuthority()));
        if (!usuaria) registrarLogin(hashDe(evento.getAuthentication().getName()), 200);
    }

    private void registrarLogin(String hash, int resultado) {
        repository.save(new RegistroAuditoria(LocalDateTime.now(), hash, "LOGIN", "/login", resultado));
    }

    private String hashDe(String email) {
        return SensitiveDataConverter.fingerprint(email.trim().toLowerCase(Locale.ROOT));
    }
}
