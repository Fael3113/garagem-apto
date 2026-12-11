CREATE TABLE pessoa (
    id serial PRIMARY KEY,
    nome varchar(100) NOT NULL,
    cpf varchar(50) UNIQUE NOT NULL,
    email varchar(100) UNIQUE NOT NULL,
    apartamento varchar (50) UNIQUE NOT NULL
);