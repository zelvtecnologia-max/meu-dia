package com.example.meu_dia_brumado.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;

class ValidacaoTest {

    @Test
    void aceitaCpfComDigitosVerificadoresCorretos() {
        assertThat(Validacao.cpfValido("52998224725")).isTrue();
    }

    @Test
    void recusaCpfInvalidoOuRepetido() {
        assertThat(Validacao.cpfValido("52998224724")).isFalse();
        assertThat(Validacao.cpfValido("11111111111")).isFalse();
        assertThat(Validacao.cpfValido("123")).isFalse();
    }

    @Test
    void mascaraCpfSemExporOMeio() {
        String mascarado = Validacao.mascararCpf("52998224725");
        assertThat(mascarado).doesNotContain("52998224725");
        assertThat(mascarado).endsWith("-**");
    }

    @Test
    void campoObrigatorioVazioEhRecusado() {
        assertThatThrownBy(() -> Validacao.obrigatorio("  ", "nome", Validacao.NOME))
                .isInstanceOf(ResponseStatusException.class);
    }

    @Test
    void campoAcimaDoLimiteEhRecusado() {
        String longo = "a".repeat(Validacao.NOME + 1);
        assertThatThrownBy(() -> Validacao.obrigatorio(longo, "nome", Validacao.NOME))
                .isInstanceOf(ResponseStatusException.class);
    }

    @Test
    void senhaCurtaEhRecusada() {
        assertThatThrownBy(() -> Validacao.senha("curta"))
                .isInstanceOf(ResponseStatusException.class);
    }
}
