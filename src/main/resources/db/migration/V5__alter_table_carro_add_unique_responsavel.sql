ALTER TABLE carro
    ADD CONSTRAINT uk_carro_responsavel UNIQUE (responsavel_id);