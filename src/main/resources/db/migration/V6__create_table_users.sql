CREATE TABLE usuarios (
    id SERIAL PRIMARY KEY,
    username varchar(255) NOT NULL UNIQUE,
    password varchar(255) NOT NULL,
    cargo varchar(50) NOT NULL,
    pessoa_id INTEGER UNIQUE,

    CONSTRAINT fk_users_pessoa
       FOREIGN KEY (pessoa_id)
           REFERENCES pessoa(id),

    CONSTRAINT chk_users_cargo
       CHECK (cargo IN ('ADMIN', 'MORADOR')),

    CONSTRAINT chk_users_admin_sem_pessoa
       CHECK (cargo <> 'ADMIN' OR pessoa_id IS NULL)
);