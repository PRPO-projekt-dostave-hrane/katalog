--liquibase formatted sql

--changeset matic:3 context:dev,test
INSERT INTO restavracija (id, ime, kuhinja, naslov, povprecna_ocena) VALUES
    ('r-1', 'Pizzeria Napoli',   'italijanska', 'Italijanska ulica 23', 4.6),
    ('r-2', 'Sushi Koi',         'japonska',    'Japonska ulica 5',     NULL),
    ('r-3', 'Gostilna Pri Lipi', 'slovenska',   'Slovenska cesta 10',   4.2);

INSERT INTO jed (id, restavracija_id, ime, opis, znesek, valuta, razpolozljiva) VALUES
    ('j-1', 'r-1', 'Margherita', 'Paradižnikova omaka, mocarela, bazilika', 9.50, 'EUR', true),
    ('j-2', 'r-1', 'Tiramisu',   NULL,                                      5.00, 'EUR', true);
--rollback DELETE FROM jed WHERE id IN ('j-1', 'j-2'); DELETE FROM restavracija WHERE id IN ('r-1', 'r-2', 'r-3');