CREATE TABLE instituicoes (
    id BIGINT NOT NULL AUTO_INCREMENT,
    nome VARCHAR(160) NOT NULL,
    endereco VARCHAR(300) NOT NULL,
    telefone VARCHAR(40),
    horario_atendimento VARCHAR(200),
    PRIMARY KEY (id)
);

CREATE TABLE servicos_atendimento (
    id BIGINT NOT NULL AUTO_INCREMENT,
    instituicao_id BIGINT NOT NULL,
    nome VARCHAR(160) NOT NULL,
    descricao VARCHAR(1000),
    forma_atendimento VARCHAR(300),
    contato VARCHAR(200),
    PRIMARY KEY (id),
    CONSTRAINT fk_servico_instituicao
        FOREIGN KEY (instituicao_id) REFERENCES instituicoes (id)
);

CREATE TABLE canais_oficiais (
    id BIGINT NOT NULL AUTO_INCREMENT,
    nome VARCHAR(120) NOT NULL,
    numero VARCHAR(40) NOT NULL,
    finalidade VARCHAR(500) NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_canal_numero UNIQUE (numero)
);

INSERT INTO canais_oficiais (nome, numero, finalidade) VALUES
    ('Polícia Militar', '190', 'Emergências e risco imediato: acione a Polícia Militar.'),
    ('Ligue 180', '180', 'Orientação sobre direitos e serviços, registro e encaminhamento de denúncias. Ligação gratuita, 24 horas por dia, todos os dias.');
