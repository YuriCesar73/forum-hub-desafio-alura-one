CREATE TABLE topicos (
    id BIGSERIAL PRIMARY KEY,
    titulo VARCHAR(255) NOT NULL,
    mensagem TEXT NOT NULL,
    nome_curso VARCHAR(120) NOT NULL,
    data_criacao TIMESTAMP NOT NULL
);

