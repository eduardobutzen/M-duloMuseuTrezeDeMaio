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
    ('Acervo recebe coleção de livros históricos',
     'Doação reúne livros e documentos que registram a história da comunidade negra de Santa Maria.',
     'O museu recebeu uma coleção de livros antigos, atas e publicações doadas por famílias da comunidade. O material passa por higienização e catalogação e ficará disponível para consulta de pesquisadores a partir do próximo semestre.',
     'imagens/livros-historicos.jpg', 'Publicada', FALSE, '2026-11-10', 'Vitor', 3),
    ('Roda de conversa reúne memórias da comunidade',
     'Encontro aberto convida moradores a compartilhar histórias, fotografias e lembranças da vida no bairro.',
     'O museu promove uma roda de conversa com moradores e frequentadores para registrar memórias da comunidade negra santa-mariense. Os relatos e fotografias trazidos pelos participantes poderão integrar o acervo, com autorização das famílias. A participação é gratuita e aberta ao público.',
     NULL, 'Publicada', TRUE, '2026-12-05', 'Vitor e Eduardo', 4),
    ('Horário especial no feriado',
     'O museu estará fechado no feriado de 7 de setembro.',
     'Em razão do feriado da Independência, o museu não abrirá no dia 7 de setembro. A visitação volta ao horário normal no dia seguinte, de terça a sábado.',
     'imagens/horario-feriado.jpg', 'Arquivada', FALSE, '2026-09-05', 'Eduardo', 2);

SHOW TABLES;
