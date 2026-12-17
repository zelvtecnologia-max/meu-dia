CREATE TABLE permissoes (
    id BIGINT NOT NULL AUTO_INCREMENT,
    nome VARCHAR(60) NOT NULL,
    descricao VARCHAR(300) NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_permissao_nome UNIQUE (nome)
);

CREATE TABLE perfis_acesso (
    id BIGINT NOT NULL AUTO_INCREMENT,
    nome VARCHAR(40) NOT NULL,
    descricao VARCHAR(300) NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_perfil_acesso_nome UNIQUE (nome)
);

CREATE TABLE perfil_acesso_permissoes (
    perfil_acesso_id BIGINT NOT NULL,
    permissao_id BIGINT NOT NULL,
    PRIMARY KEY (perfil_acesso_id, permissao_id),
    CONSTRAINT fk_pap_perfil FOREIGN KEY (perfil_acesso_id) REFERENCES perfis_acesso (id),
    CONSTRAINT fk_pap_permissao FOREIGN KEY (permissao_id) REFERENCES permissoes (id)
);

INSERT INTO permissoes (id, nome, descricao) VALUES
    (1, 'GERENCIAR_CONTEUDOS', 'Criar, editar e remover conteúdos públicos.'),
    (2, 'GERENCIAR_DIRETORIO', 'Gerenciar instituições, serviços, regiões e equipes.'),
    (3, 'GERENCIAR_USUARIOS', 'Criar e administrar contas da equipe.'),
    (4, 'CONSULTAR_RELATORIOS', 'Consultar alertas e relatórios de gestão.'),
    (5, 'CONSULTAR_AUDITORIA', 'Consultar os registros de auditoria.'),
    (6, 'GERENCIAR_CONFIGURACOES', 'Administrar configurações de privacidade.'),
    (7, 'OPERAR_ATENDIMENTOS', 'Consultar e registrar dados de operação.');

INSERT INTO perfis_acesso (id, nome, descricao) VALUES
    (1, 'ADMINISTRADOR', 'Acesso administrativo completo.'),
    (2, 'SUPERVISOR', 'Acesso de gestão e acompanhamento operacional.'),
    (3, 'AGENTE', 'Acesso às atividades de operação.');

INSERT INTO perfil_acesso_permissoes (perfil_acesso_id, permissao_id)
SELECT 1, id FROM permissoes;
INSERT INTO perfil_acesso_permissoes (perfil_acesso_id, permissao_id) VALUES
    (2, 4), (2, 7), (3, 7);

ALTER TABLE usuarios_administrativos
    ADD COLUMN tipo_usuario VARCHAR(30) NOT NULL DEFAULT 'PROFISSIONAL',
    ADD COLUMN perfil_acesso_id BIGINT NULL;

UPDATE usuarios_administrativos
SET perfil_acesso_id = CASE perfil
    WHEN 'ADMINISTRADOR' THEN 1
    WHEN 'SUPERVISOR' THEN 2
    WHEN 'AGENTE' THEN 3
END,
tipo_usuario = CASE perfil
    WHEN 'ADMINISTRADOR' THEN 'ADMINISTRADOR'
    ELSE 'PROFISSIONAL'
END;

ALTER TABLE usuarios_administrativos
    MODIFY COLUMN perfil_acesso_id BIGINT NOT NULL,
    ADD CONSTRAINT fk_usuario_perfil_acesso FOREIGN KEY (perfil_acesso_id) REFERENCES perfis_acesso (id),
    DROP COLUMN perfil;
