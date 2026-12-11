ALTER TABLE carro
    ADD COLUMN vaga_id INTEGER;

ALTER TABLE carro
    ADD CONSTRAINT fk_carro_vaga
        FOREIGN KEY (vaga_id) REFERENCES vaga (id);

ALTER TABLE carro
    ADD CONSTRAINT uk_carro_vaga
        UNIQUE (vaga_id);