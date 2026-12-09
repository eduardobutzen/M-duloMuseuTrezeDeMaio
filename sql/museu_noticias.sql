SET NAMES utf8mb4;

CREATE DATABASE IF NOT EXISTS museu_noticias;

USE museu_noticias;

CREATE TABLE categoria (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(50) NOT NULL,
    CONSTRAINT uq_categoria_nome UNIQUE (nome)
);

CREATE TABLE noticia (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(150) NOT NULL,
    resumo VARCHAR(300) NOT NULL,
    texto TEXT NOT NULL,
    imagem VARCHAR(255) NULL,
    situacao VARCHAR(20) NOT NULL DEFAULT 'Rascunho',
    destaque BOOLEAN NOT NULL DEFAULT FALSE,
    data_publicacao DATE NULL,
    autor VARCHAR(100) NOT NULL,
    categoria_id INT NOT NULL,
    CONSTRAINT ck_noticia_situacao CHECK (situacao IN ('Rascunho', 'Publicada', 'Arquivada')),
    FOREIGN KEY (categoria_id) REFERENCES categoria(id)
);

INSERT INTO categoria (nome)
VALUES
    ('Exposições'),
    ('Eventos'),
    ('Acervo'),
    ('Comunidade'),
    ('Oficinas'),
    ('Datas Comemorativas');

INSERT INTO noticia (titulo, resumo, texto, imagem, situacao, destaque, data_publicacao, autor, categoria_id)
VALUES
    ('Livros Históricos',
     'Livros.',
     'Teste',
     'imagens/livros-historicos.jpg', 'Publicada', FALSE, '2026-11-10', 'Vitor', 3),
    ('Teste',
     'teste',
     'Texto em elaboração: definir datas e vagas antes de publicar.',
     NULL, 'Publicada', TRUE, '2026-12-05', 'Vitor e Eduardo', 4),
    ('Horário especial no feriado',
     'Aviso sobre o funcionamento do museu no feriado.',
     'Aviso já vencido, mantido como histórico.',
     'imagens/horario-feriado.jpg', 'Arquivada', FALSE, '2026-09-05', 'Eduardo', 2);

SHOW TABLES;
