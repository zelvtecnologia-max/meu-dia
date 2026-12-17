CREATE TABLE regioes (
    id BIGINT NOT NULL AUTO_INCREMENT,
    nome VARCHAR(120) NOT NULL,
    municipio VARCHAR(120) NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_regiao_nome_municipio UNIQUE (nome, municipio)
);

CREATE TABLE vitimas (
    id BIGINT NOT NULL AUTO_INCREMENT,
    nome VARCHAR(160) NOT NULL,
    cpf VARCHAR(11) NOT NULL,
    endereco VARCHAR(300) NOT NULL,
    telefone VARCHAR(40) NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_vitima_cpf UNIQUE (cpf)
);

CREATE TABLE agressores (
    id BIGINT NOT NULL AUTO_INCREMENT,
    nome VARCHAR(160) NOT NULL,
    cpf VARCHAR(11),
    endereco VARCHAR(300),
    telefone VARCHAR(40),
    PRIMARY KEY (id),
    CONSTRAINT uk_agressor_cpf UNIQUE (cpf)
);

CREATE TABLE agentes (
    id BIGINT NOT NULL AUTO_INCREMENT,
    usuario_id BIGINT NOT NULL,
    matricula VARCHAR(40) NOT NULL,
    posto VARCHAR(120),
    contato VARCHAR(40),
    PRIMARY KEY (id),
    CONSTRAINT uk_agente_usuario UNIQUE (usuario_id),
    CONSTRAINT uk_agente_matricula UNIQUE (matricula),
    CONSTRAINT fk_agente_usuario FOREIGN KEY (usuario_id) REFERENCES usuarios_administrativos (id)
);

CREATE TABLE rondas (
    id BIGINT NOT NULL AUTO_INCREMENT,
    data_hora DATETIME NOT NULL,
    local VARCHAR(300) NOT NULL,
    situacao VARCHAR(120) NOT NULL,
    observacoes VARCHAR(2000),
    regiao_id BIGINT NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_ronda_regiao FOREIGN KEY (regiao_id) REFERENCES regioes (id)
);

CREATE TABLE ronda_agentes (
    ronda_id BIGINT NOT NULL,
    agente_id BIGINT NOT NULL,
    PRIMARY KEY (ronda_id, agente_id),
    CONSTRAINT fk_ronda_agente_ronda FOREIGN KEY (ronda_id) REFERENCES rondas (id) ON DELETE CASCADE,
    CONSTRAINT fk_ronda_agente_agente FOREIGN KEY (agente_id) REFERENCES agentes (id)
);

CREATE TABLE medidas_protetivas (
    id BIGINT NOT NULL AUTO_INCREMENT,
    identificacao VARCHAR(100) NOT NULL,
    tipo VARCHAR(160) NOT NULL,
    data_inicio DATE NOT NULL,
    data_fim DATE,
    status VARCHAR(30) NOT NULL,
    vitima_id BIGINT NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_medida_vitima FOREIGN KEY (vitima_id) REFERENCES vitimas (id)
);

CREATE TABLE ocorrencias (
    id BIGINT NOT NULL AUTO_INCREMENT,
    descricao VARCHAR(2000) NOT NULL,
    data_hora DATETIME NOT NULL,
    local VARCHAR(300) NOT NULL,
    situacao VARCHAR(120) NOT NULL,
    observacoes VARCHAR(2000),
    vitima_id BIGINT NOT NULL,
    agressor_id BIGINT,
    regiao_id BIGINT NOT NULL,
    medida_protetiva_id BIGINT,
    PRIMARY KEY (id),
    CONSTRAINT fk_ocorrencia_vitima FOREIGN KEY (vitima_id) REFERENCES vitimas (id),
    CONSTRAINT fk_ocorrencia_agressor FOREIGN KEY (agressor_id) REFERENCES agressores (id),
    CONSTRAINT fk_ocorrencia_regiao FOREIGN KEY (regiao_id) REFERENCES regioes (id),
    CONSTRAINT fk_ocorrencia_medida FOREIGN KEY (medida_protetiva_id) REFERENCES medidas_protetivas (id)
);

CREATE TABLE alertas_medida (
    id BIGINT NOT NULL AUTO_INCREMENT,
    medida_protetiva_id BIGINT NOT NULL,
    data_hora DATETIME NOT NULL,
    tipo VARCHAR(40) NOT NULL,
    mensagem VARCHAR(500) NOT NULL,
    status VARCHAR(30) NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_alerta_medida_tipo UNIQUE (medida_protetiva_id, tipo),
    CONSTRAINT fk_alerta_medida FOREIGN KEY (medida_protetiva_id) REFERENCES medidas_protetivas (id)
);
