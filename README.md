# Módulo de Notícias - Museu Treze de Maio

Trabalho final de Laboratório de Desenvolvimento de Software (UFN, 2026/2). Aplicação desktop para a equipe do museu cadastrar categorias e notícias e para o público acompanhar as publicações em um feed.

## Grupo

-
-

## Tecnologias

Java 17+, JavaFX 21, Maven e MySQL 8 (JDBC).

## Como executar

**1. Criar o banco** (tabelas e dados de exemplo):

```
mysql -u root -p < sql/museu_noticias.sql
```

**2. Configurar o acesso** (copiar o modelo e colocar a senha do seu MySQL):

```
cp db.properties.example db.properties
```

**3. Rodar** a partir da raiz do projeto:

- IntelliJ: abrir a pasta do projeto e executar a classe `trab.ufn.museu.Main`.
- Terminal: `mvn clean javafx:run`

A classe `Main` existe porque a JVM não inicia uma classe que estende `Application` (`App`) quando o JavaFX está no classpath.

## Estrutura

| Pasta | Conteúdo |
|---|---|
| `src/main/java/trab/ufn/museu` | `model`, `dao`, `controller` e `util` |
| `src/main/resources/trab/ufn/museu` | telas `.fxml` (`view`) e estilo (`css`) |
| `sql/` | script de criação e carga inicial |
| `imagens/` | capas das notícias de exemplo (o banco guarda o caminho relativo) |
| `docs/` | especificação de requisitos (PDF), diagramas e print do Scene Builder |
| `apresentacao/` | slides (PDF), roteiro e vídeo de demonstração |

O `db.properties` guarda a senha e fica fora do Git.
