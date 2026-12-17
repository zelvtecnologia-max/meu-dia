ALTER TABLE vitimas
    DROP INDEX uk_vitima_cpf,
    MODIFY nome VARCHAR(900) NOT NULL,
    MODIFY cpf VARCHAR(80) NOT NULL,
    MODIFY endereco VARCHAR(1800) NOT NULL,
    MODIFY telefone VARCHAR(200) NOT NULL,
    ADD COLUMN cpf_hash VARCHAR(64) NOT NULL,
    ADD CONSTRAINT uk_vitima_cpf_hash UNIQUE (cpf_hash);

ALTER TABLE agressores
    DROP INDEX uk_agressor_cpf,
    MODIFY nome VARCHAR(900) NOT NULL,
    MODIFY cpf VARCHAR(80),
    MODIFY endereco VARCHAR(1800),
    MODIFY telefone VARCHAR(200);

ALTER TABLE contatos_confianca
    MODIFY nome VARCHAR(900) NOT NULL,
    MODIFY telefone VARCHAR(200) NOT NULL;

ALTER TABLE informacoes_seguranca
    MODIFY titulo VARCHAR(1200) NOT NULL,
    MODIFY descricao TEXT NOT NULL;

ALTER TABLE ocorrencias
    MODIFY descricao TEXT NOT NULL,
    MODIFY local VARCHAR(1800) NOT NULL,
    MODIFY observacoes TEXT;

ALTER TABLE medidas_protetivas
    MODIFY identificacao VARCHAR(600) NOT NULL,
    MODIFY tipo VARCHAR(900) NOT NULL;

ALTER TABLE testemunhos
    MODIFY texto TEXT NOT NULL;
