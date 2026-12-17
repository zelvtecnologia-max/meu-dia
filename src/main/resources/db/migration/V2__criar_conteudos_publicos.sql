CREATE TABLE conteudos_educativos (
    id BIGINT NOT NULL AUTO_INCREMENT,
    titulo VARCHAR(200) NOT NULL,
    texto VARCHAR(5000) NOT NULL,
    categoria VARCHAR(120) NOT NULL,
    fonte VARCHAR(500) NOT NULL,
    data_revisao DATE NOT NULL,
    publicado BOOLEAN NOT NULL DEFAULT FALSE,
    PRIMARY KEY (id)
);

CREATE TABLE testemunhos (
    id BIGINT NOT NULL AUTO_INCREMENT,
    texto VARCHAR(5000) NOT NULL,
    data_publicacao DATE,
    status VARCHAR(30) NOT NULL DEFAULT 'RASCUNHO',
    autorizado_publicacao BOOLEAN NOT NULL DEFAULT FALSE,
    PRIMARY KEY (id)
);

INSERT INTO conteudos_educativos
    (titulo, texto, categoria, fonte, data_revisao, publicado)
VALUES
    (
        'Formas de violência doméstica e familiar',
        'A Lei Maria da Penha prevê formas de violência física, psicológica, sexual, patrimonial, moral e vicária. A violência vicária ocorre quando alguém atinge pessoas da rede de vínculos da mulher com a finalidade de causar sofrimento ou exercer controle. Para orientação sobre direitos e serviços, procure o Ligue 180; em situação de emergência, acione o 190.',
        'Direitos e prevenção',
        'https://www.gov.br/mulheres/pt-br/central-de-conteudos/noticias/2026/agosto-defeso-eleitoral/lei-maria-da-penha-conheca-os-seis-tipos-de-violencia-domestica-e-familiar-contra-a-mulher-previstos-na-lei',
        CURRENT_DATE,
        TRUE
    ),
    (
        'Medidas protetivas de urgência',
        'As medidas protetivas de urgência são previstas na Lei Maria da Penha e podem incluir, conforme o caso, afastamento do lar e proibição de aproximação ou contato. A avaliação e a concessão cabem às autoridades competentes. O Ligue 180 oferece orientação sobre direitos e serviços da rede de atendimento; em situação de emergência, acione o 190.',
        'Direitos e proteção',
        'https://www.gov.br/mulheres/pt-br/central-de-conteudos/noticias/2026/agosto-defeso-eleitoral/medidas-protetivas-o-que-sao-como-funcionam-e-como-solicitar-em-casos-de-violencia-domestica-e-familiar',
        CURRENT_DATE,
        TRUE
    );
