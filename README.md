# Módulo de Notícias - Museu Treze de Maio

Trabalho final de Laboratório de Desenvolvimento de Software (UFN, 2026/2). Aplicação desktop para a equipe do museu cadastrar categorias e notícias e para o público acompanhar as publicações em um feed.

## Grupo

- Eduardo Butzen
- Vitor Dorneles

## Tecnologias

Java 17+, JavaFX 21, Maven e MySQL 8 (JDBC).

## Como executar

Requisitos: Java 17+ e MySQL 8.0.16+.

**1. Criar o banco** (tabelas e dados de exemplo):

- MySQL Workbench (qualquer sistema): abrir `sql/museu_noticias.sql` e executar.
- Terminal (Linux, macOS ou `cmd` do Windows): `mysql -u root -p < sql/museu_noticias.sql`

O script roda uma vez só.

**2. Configurar o acesso** (copiar o modelo e colocar a senha do seu MySQL em `db.senha`):

- Linux, macOS ou PowerShell: `cp db.properties.example db.properties`
- `cmd` do Windows: `copy db.properties.example db.properties`

**3. Rodar** a partir da raiz do projeto:

- IntelliJ (recomendado, já tem o Maven): abrir a pasta do projeto e executar a classe `trab.ufn.museu.Main`.
- Terminal (precisa do Maven instalado): `mvn clean javafx:run`

## Estrutura

| Pasta | Conteúdo |
|---|---|
| `src/main/java/trab/ufn/museu` | `model`, `dao`, `controller` e `util` |
| `src/main/resources/trab/ufn/museu` | telas `.fxml` (`view`) e estilo (`css`) |
| `sql/` | script de criação e carga inicial |
| `imagens/` | capas das notícias de exemplo (o banco guarda o caminho relativo) |
| `docs/` | especificação de requisitos e relatório final (PDF), diagramas e print do Scene Builder |
| `apresentacao/` | slides |

O `db.properties` guarda a senha e fica fora do Git.
