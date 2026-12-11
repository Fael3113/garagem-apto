CREATE TABLE carro_vaga (
    carro_id INTEGER NOT NULL UNIQUE,
    vaga_id INTEGER NOT NULL UNIQUE,

    PRIMARY KEY (carro_id, vaga_id),

    FOREIGN KEY (carro_id) REFERENCES carro(id),
    FOREIGN KEY (vaga_id) REFERENCES vaga(id)
);