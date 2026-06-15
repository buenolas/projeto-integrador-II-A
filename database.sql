CREATE DATABASE IF NOT EXISTS agenda_telefonica
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE agenda_telefonica;

DROP TABLE IF EXISTS contatos;

CREATE TABLE contatos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    telefone VARCHAR(20) NOT NULL,
    email VARCHAR(100) NOT NULL
);

INSERT INTO contatos (nome, telefone, email) VALUES
    ('Ana Souza', '(62) 99999-1111', 'ana.souza@email.com'),
    ('Bruno Lima', '(62) 98888-2222', 'bruno.lima@email.com'),
    ('Carla Mendes', '(62) 97777-3333', 'carla.mendes@email.com');
