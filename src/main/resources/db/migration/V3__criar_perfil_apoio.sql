CREATE TABLE usuarias (
    id BIGINT NOT NULL AUTO_INCREMENT,
    PRIMARY KEY (id)
);

CREATE TABLE perfis_apoio (
    id BIGINT NOT NULL AUTO_INCREMENT,
    usuaria_id BIGINT NOT NULL,
    data_atualizacao DATETIME NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_perfil_apoio_usuaria UNIQUE (usuaria_id),
    CONSTRAINT fk_perfil_apoio_usuaria
        FOREIGN KEY (usuaria_id) REFERENCES usuarias (id)
);

CREATE TABLE contatos_confianca (
    id BIGINT NOT NULL AUTO_INCREMENT,
    perfil_apoio_id BIGINT NOT NULL,
    nome VARCHAR(160) NOT NULL,
    telefone VARCHAR(40) NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_contato_perfil_apoio
        FOREIGN KEY (perfil_apoio_id) REFERENCES perfis_apoio (id)
);

CREATE TABLE informacoes_seguranca (
    id BIGINT NOT NULL AUTO_INCREMENT,
    perfil_apoio_id BIGINT NOT NULL,
    titulo VARCHAR(200) NOT NULL,
    descricao VARCHAR(2000) NOT NULL,
    data_atualizacao DATETIME NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_informacao_perfil_apoio
        FOREIGN KEY (perfil_apoio_id) REFERENCES perfis_apoio (id)
);
