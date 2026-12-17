package com.example.meu_dia_brumado.service;

import java.nio.charset.StandardCharsets;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public final class Validacao {
    public static final int NOME = 160;
    public static final int ENDERECO = 300;
    public static final int TELEFONE = 20;
    public static final int TITULO = 200;
    public static final int TEXTO_CURTO = 500;
    public static final int TEXTO_LONGO = 5000;

    private Validacao() {}

    public static String obrigatorio(String valor, String campo, int maximo) {
        if (valor == null || valor.isBlank()) {
            throw erro(HttpStatus.BAD_REQUEST, "Campo obrigatório não informado: " + campo);
        }
        return limitar(valor.trim(), campo, maximo);
    }

    public static String opcional(String valor, String campo, int maximo) {
        if (valor == null || valor.isBlank()) return null;
        return limitar(valor.trim(), campo, maximo);
    }

    private static String limitar(String valor, String campo, int maximo) {
        if (valor.length() > maximo) {
            throw erro(HttpStatus.BAD_REQUEST, "Campo muito longo: " + campo + " (máximo de " + maximo + " caracteres)");
        }
        return valor;
    }

    public static String email(String valor) {
        String normalizado = valor == null ? "" : valor.trim().toLowerCase(java.util.Locale.ROOT);
        int arroba = normalizado.indexOf('@');
        if (normalizado.length() > 150 || arroba < 1 || arroba != normalizado.lastIndexOf('@')
                || arroba == normalizado.length() - 1 || normalizado.contains(" ")) {
            throw erro(HttpStatus.BAD_REQUEST, "Informe um e-mail válido");
        }
        return normalizado;
    }

    public static String senha(String valor) {
        if (valor == null || valor.length() < 12) {
            throw erro(HttpStatus.BAD_REQUEST, "A senha precisa ter pelo menos 12 caracteres");
        }
        if (valor.getBytes(StandardCharsets.UTF_8).length > 72) {
            throw erro(HttpStatus.BAD_REQUEST, "A senha pode ter no máximo 72 bytes");
        }
        return valor;
    }

    public static String cpf(String valor) {
        String digitos = valor == null ? "" : valor.replaceAll("\\D", "");
        if (!cpfValido(digitos)) throw erro(HttpStatus.BAD_REQUEST, "CPF inválido");
        return digitos;
    }

    public static boolean cpfValido(String cpf) {
        if (cpf == null || cpf.length() != 11 || !cpf.chars().allMatch(Character::isDigit)) return false;
        if (cpf.chars().distinct().count() == 1) return false;
        return digitoVerificador(cpf, 9) == cpf.charAt(9) - '0'
                && digitoVerificador(cpf, 10) == cpf.charAt(10) - '0';
    }

    private static int digitoVerificador(String cpf, int quantidade) {
        int soma = 0;
        for (int i = 0; i < quantidade; i++) soma += (cpf.charAt(i) - '0') * (quantidade + 1 - i);
        int resto = (soma * 10) % 11;
        return resto == 10 ? 0 : resto;
    }

    public static String mascararCpf(String cpf) {
        if (cpf == null || cpf.length() != 11) return null;
        return "***." + cpf.substring(3, 6) + "." + cpf.substring(6, 9) + "-**";
    }

    public static ResponseStatusException erro(HttpStatus status, String mensagem) {
        return new ResponseStatusException(status, mensagem);
    }

    public static ResponseStatusException naoEncontrado(String item) {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, item + " não encontrado(a)");
    }
}
