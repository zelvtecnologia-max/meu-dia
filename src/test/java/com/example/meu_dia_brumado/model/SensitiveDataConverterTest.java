package com.example.meu_dia_brumado.model;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class SensitiveDataConverterTest {

    @BeforeAll
    static void configurar() {
        SensitiveDataConverter.configure("MDEyMzQ1Njc4OWFiY2RlZjAxMjM0NTY3ODlhYmNkZWY=");
    }

    @Test
    void cifraEDecifraSemPerdas() {
        SensitiveDataConverter conversor = new SensitiveDataConverter();
        String cifrado = conversor.convertToDatabaseColumn("Rua das Flores, 10");
        assertThat(cifrado).startsWith("enc:v1:").doesNotContain("Flores");
        assertThat(conversor.convertToEntityAttribute(cifrado)).isEqualTo("Rua das Flores, 10");
    }

    @Test
    void cifrasDoMesmoTextoSaoDiferentes() {
        SensitiveDataConverter conversor = new SensitiveDataConverter();
        assertThat(conversor.convertToDatabaseColumn("abc")).isNotEqualTo(conversor.convertToDatabaseColumn("abc"));
    }

    @Test
    void impressaoDigitalEhEstavel() {
        assertThat(SensitiveDataConverter.fingerprint("a@b.com")).isEqualTo(SensitiveDataConverter.fingerprint("a@b.com"));
    }
}
