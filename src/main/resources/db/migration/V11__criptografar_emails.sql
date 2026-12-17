ALTER TABLE usuarios_administrativos
    DROP INDEX uk_usuario_administrativo_email,
    MODIFY email VARCHAR(1200) NOT NULL,
    ADD COLUMN email_hash VARCHAR(64) NOT NULL,
    ADD CONSTRAINT uk_usuario_administrativo_email_hash UNIQUE (email_hash);

ALTER TABLE usuarias
    DROP INDEX uk_usuaria_email,
    MODIFY email VARCHAR(1200) NOT NULL,
    ADD COLUMN email_hash VARCHAR(64) NOT NULL,
    ADD CONSTRAINT uk_usuaria_email_hash UNIQUE (email_hash);
