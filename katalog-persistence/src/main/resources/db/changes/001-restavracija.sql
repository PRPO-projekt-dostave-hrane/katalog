--liquibase formatted sql

--changeset matic:1
CREATE TABLE restavracija (
    id               VARCHAR(64)  PRIMARY KEY,
    ime              VARCHAR(120) NOT NULL,
    kuhinja          VARCHAR(60)  NOT NULL,
    naslov           VARCHAR(200) NOT NULL,
    povprecna_ocena  NUMERIC(2,1)
);
--rollback DROP TABLE restavracija;