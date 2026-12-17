CREATE TABLE relatorios_estatisticos (
    id_relatorio BIGINT NOT NULL AUTO_INCREMENT,
    periodo VARCHAR(80) NOT NULL,
    data_geracao DATE NOT NULL,
    indicadores_anonimizados LONGTEXT NOT NULL,
    PRIMARY KEY (id_relatorio)
);
