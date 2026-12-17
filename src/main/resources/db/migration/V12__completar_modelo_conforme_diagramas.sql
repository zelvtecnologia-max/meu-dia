ALTER TABLE alertas_medida
    ADD INDEX idx_alerta_medida (medida_protetiva_id);

ALTER TABLE alertas_medida
    DROP INDEX uk_alerta_medida_tipo,
    ADD COLUMN referencia VARCHAR(60) NOT NULL DEFAULT '';

UPDATE alertas_medida SET referencia = CONCAT('legado:', id) WHERE referencia = '';

ALTER TABLE alertas_medida
    ALTER COLUMN referencia DROP DEFAULT,
    ADD CONSTRAINT uk_alerta_medida_tipo_ref UNIQUE (medida_protetiva_id, tipo, referencia);

ALTER TABLE ocorrencias
    ADD COLUMN ronda_id BIGINT NULL,
    ADD CONSTRAINT fk_ocorrencia_ronda FOREIGN KEY (ronda_id) REFERENCES rondas (id);

ALTER TABLE medidas_protetivas
    ADD COLUMN agressor_id BIGINT NULL,
    ADD CONSTRAINT fk_medida_agressor FOREIGN KEY (agressor_id) REFERENCES agressores (id);

CREATE TABLE supervisores (
    id BIGINT NOT NULL AUTO_INCREMENT,
    usuario_id BIGINT NOT NULL,
    matricula VARCHAR(40) NOT NULL,
    setor VARCHAR(120),
    PRIMARY KEY (id),
    CONSTRAINT uk_supervisor_usuario UNIQUE (usuario_id),
    CONSTRAINT uk_supervisor_matricula UNIQUE (matricula),
    CONSTRAINT fk_supervisor_usuario FOREIGN KEY (usuario_id) REFERENCES usuarios_administrativos (id)
);

CREATE TABLE configuracoes_privacidade (
    id BIGINT NOT NULL AUTO_INCREMENT,
    nome VARCHAR(120) NOT NULL,
    valor VARCHAR(500) NOT NULL,
    data_atualizacao DATE NOT NULL,
    notificacoes_discretas BOOLEAN NOT NULL DEFAULT FALSE,
    preferencias_notificacao VARCHAR(300),
    PRIMARY KEY (id),
    CONSTRAINT uk_configuracao_privacidade_nome UNIQUE (nome)
);

CREATE INDEX idx_ocorrencias_data ON ocorrencias (data_hora);
CREATE INDEX idx_rondas_data ON rondas (data_hora);
