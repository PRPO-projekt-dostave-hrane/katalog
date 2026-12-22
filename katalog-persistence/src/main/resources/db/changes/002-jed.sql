--liquibase formatted sql

--changeset matic:2
CREATE TABLE jed (
    id               VARCHAR(64)   PRIMARY KEY,
    restavracija_id  VARCHAR(64)   NOT NULL REFERENCES restavracija(id),
    ime              VARCHAR(120)  NOT NULL,
    opis             VARCHAR(500),
    znesek           NUMERIC(10,2) NOT NULL,
    valuta           VARCHAR(3)    NOT NULL,
    razpolozljiva    BOOLEAN       NOT NULL,
    verzija          BIGINT        NOT NULL DEFAULT 0
);
CREATE INDEX jed_restavracija ON jed (restavracija_id);
--rollback DROP TABLE jed;