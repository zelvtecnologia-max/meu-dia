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

INSERT INTO canais_oficiais (nome, numero, finalidade) VALUES
    ('Polícia Militar', '190', 'Emergências e risco imediato: acione a Polícia Militar.'),
    ('Ligue 180', '180', 'Orientação sobre direitos e serviços, registro e encaminhamento de denúncias. Ligação gratuita, 24 horas por dia, todos os dias.');

INSERT INTO conteudos_educativos
    (titulo, texto, categoria, fonte, data_revisao, publicado)
VALUES
    (
        'Formas de violência doméstica e familiar',
        'A Lei Maria da Penha prevê formas de violência física, psicológica, sexual, patrimonial e moral. Para orientação sobre direitos e serviços, procure o Ligue 180; em situação de emergência, acione o 190.',
        'Direitos e prevenção',
        'Lei Maria da Penha — Lei nº 11.340/2006',
        CURRENT_DATE,
        TRUE
    ),
    (
        'Medidas protetivas de urgência',
        'As medidas protetivas de urgência são previstas na Lei Maria da Penha e podem incluir, conforme o caso, afastamento do lar e proibição de aproximação ou contato. A avaliação e a concessão cabem às autoridades competentes.',
        'Direitos e proteção',
        'Lei Maria da Penha — Lei nº 11.340/2006',
        CURRENT_DATE,
        TRUE
    );
