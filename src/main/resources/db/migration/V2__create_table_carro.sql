CREATE TABLE carro (
    id serial PRIMARY KEY,
    modelo varchar(100) NOT NULL,
    placa varchar(50) UNIQUE NOT NULL,
    responsavel_id INTEGER NOT NULL,

    CONSTRAINT fk_carro_pessoa
    FOREIGN KEY (responsavel_id) REFERENCES pessoa (id)
);