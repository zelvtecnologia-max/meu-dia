CREATE TABLE registros_auditoria (
    id BIGINT NOT NULL AUTO_INCREMENT,
    data_hora DATETIME NOT NULL,
    usuario VARCHAR(190),
    operacao VARCHAR(10) NOT NULL,
    recurso VARCHAR(300) NOT NULL,
    resultado INTEGER NOT NULL,
    PRIMARY KEY (id),
    INDEX idx_auditoria_data (data_hora),
    INDEX idx_auditoria_usuario (usuario)
);
