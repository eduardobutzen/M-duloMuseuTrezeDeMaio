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
    ('Oficinas');

INSERT INTO noticia (titulo, resumo, texto, situacao, destaque, data_publicacao, autor, categoria_id)
VALUES
    ('Nova exposição sobre os clubes sociais negros',
     'Mostra reúne fotografias e documentos da vida associativa da comunidade negra.',
     'O museu inaugura uma exposição com fotografias, atas e convites de bailes. A visitação é gratuita, de terça a sábado.',
     'Publicada', TRUE, '2026-12-01', 'Ana Souza', 1),
    ('Oficina de turbantes abre inscrições',
     'Atividade gratuita ensina técnicas de amarração e a história do turbante.',
     'Além das técnicas de amarração, o encontro aborda o significado cultural do turbante. As vagas são limitadas.',
     'Publicada', FALSE, '2026-11-28', 'Ana Souza', 5),
    ('Acervo recebe doação de fotografias de família',
     'Imagens das décadas de 1950 e 1960 passam por catalogação.',
     'O material está sendo higienizado e catalogado e deve ficar disponível para pesquisa no próximo semestre.',
     'Publicada', FALSE, '2026-11-10', 'Ana Souza', 3),
    ('Mutirão de digitalização do acervo',
     'Chamada para voluntários.',
     'Texto em elaboração: definir datas e vagas antes de publicar.',
     'Rascunho', FALSE, NULL, 'Ana Souza', 4),
    ('Horário especial no feriado',
     'Aviso sobre o funcionamento do museu no feriado.',
     'Aviso já vencido, mantido como histórico.',
     'Arquivada', FALSE, '2026-09-05', 'Ana Souza', 2);

SHOW TABLES;
