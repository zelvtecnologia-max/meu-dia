package com.example.meu_dia_brumado.model;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

@Converter
public class SensitiveDataConverter implements AttributeConverter<String, String> {
    private static final String PREFIX = "enc:v1:";
    private static final int NONCE_LENGTH = 12;
    private static final SecureRandom RANDOM = new SecureRandom();
    private static volatile String configuredKey;

    public static void configure(String base64Key) {
        configuredKey = base64Key;
    }

    @Override
    public String convertToDatabaseColumn(String value) {
        if (value == null) return null;
        try {
            byte[] nonce = new byte[NONCE_LENGTH];
            RANDOM.nextBytes(nonce);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(Cipher.ENCRYPT_MODE, encryptionKey(), new GCMParameterSpec(128, nonce));
            byte[] encrypted = cipher.doFinal(value.getBytes(StandardCharsets.UTF_8));
            byte[] result = new byte[nonce.length + encrypted.length];
            System.arraycopy(nonce, 0, result, 0, nonce.length);
            System.arraycopy(encrypted, 0, result, nonce.length, encrypted.length);
            return PREFIX + Base64.getEncoder().encodeToString(result);
        } catch (GeneralSecurityException exception) {
            throw new IllegalStateException("Não foi possível criptografar dado sensível", exception);
        }
    }

    @Override
    public String convertToEntityAttribute(String value) {
        if (value == null) return null;
        if (!value.startsWith(PREFIX)) {
            throw new IllegalStateException("Campo sensível armazenado sem criptografia; migre os dados antes de liberar a leitura");
        }
        try {
            byte[] encoded = Base64.getDecoder().decode(value.substring(PREFIX.length()));
            if (encoded.length <= NONCE_LENGTH) throw new IllegalArgumentException("Valor criptografado inválido");
            byte[] nonce = Arrays.copyOfRange(encoded, 0, NONCE_LENGTH);
            byte[] ciphertext = Arrays.copyOfRange(encoded, NONCE_LENGTH, encoded.length);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(Cipher.DECRYPT_MODE, encryptionKey(), new GCMParameterSpec(128, nonce));
            return new String(cipher.doFinal(ciphertext), StandardCharsets.UTF_8);
        } catch (GeneralSecurityException | IllegalArgumentException exception) {
            throw new IllegalStateException("Não foi possível descriptografar dado sensível; verifique a chave", exception);
        }
    }

    public static String fingerprint(String value) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            byte[] indexKey = MessageDigest.getInstance("SHA-256")
                    .digest(concat("Meu Dia lookup index v1".getBytes(StandardCharsets.UTF_8), encryptionKey().getEncoded()));
            mac.init(new SecretKeySpec(indexKey, "HmacSHA256"));
            byte[] bytes = mac.doFinal(value.getBytes(StandardCharsets.UTF_8));
            return java.util.HexFormat.of().formatHex(bytes);
        } catch (GeneralSecurityException exception) {
            throw new IllegalStateException("Não foi possível gerar índice do dado sensível", exception);
        }
    }

    public static void validateKey() { encryptionKey(); }

    private static SecretKeySpec encryptionKey() {
        String encoded = configuredKey;
        if (encoded == null || encoded.isBlank()) encoded = System.getenv("SECURITY_ENCRYPTION_KEY");
        if (encoded == null || encoded.isBlank()) {
            throw new IllegalStateException("Configure SECURITY_ENCRYPTION_KEY com uma chave Base64 de 32 bytes");
        }
        try {
            byte[] key = Base64.getDecoder().decode(encoded);
            if (key.length != 32) throw new IllegalArgumentException("A chave precisa ter 32 bytes");
            return new SecretKeySpec(key, "AES");
        } catch (IllegalArgumentException exception) {
            throw new IllegalStateException("SECURITY_ENCRYPTION_KEY deve ser Base64 e representar 32 bytes", exception);
        }
    }

    private static byte[] concat(byte[] first, byte[] second) {
        byte[] result = Arrays.copyOf(first, first.length + second.length);
        System.arraycopy(second, 0, result, first.length, second.length);
        return result;
    }
}
