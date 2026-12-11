CREATE TABLE vaga (
    id SERIAL PRIMARY KEY,
    numero VARCHAR(10) NOT NULL,
    bloco VARCHAR(10) NOT NULL,
    CONSTRAINT uk_vaga_numero_bloco UNIQUE (numero, bloco)
);