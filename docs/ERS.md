# Especificação de Requisitos de Software (ERS)
## Módulo de Notícias do Museu Treze de Maio

| | |
|---|---|
| **Disciplina** | Laboratório de Desenvolvimento de Software — UFN |
| **Grupo** | _(nomes completos)_ |
| **Versão** | 0.1 (rascunho) — 05/12/2026 |

---

## 1. Introdução

### 1.1 Propósito
Este documento descreve os requisitos do Módulo de Notícias do Museu Treze de Maio. Ele serve de base para o desenvolvimento, os testes e a apresentação do sistema.

### 1.2 Escopo
O Museu Treze de Maio, de Santa Maria, preserva e valoriza a cultura afro-brasileira. Hoje a divulgação das suas atividades (exposições, eventos, ações com a comunidade, novas aquisições do acervo, oficinas e datas comemorativas) depende de redes sociais e canais informais.

O módulo de notícias permite que a equipe do museu cadastre, organize por categoria e publique notícias, e que o público acompanhe as publicações por um feed. O sistema é uma aplicação desktop em Java/JavaFX com banco de dados MySQL próprio.

### 1.3 Definições
| Termo | Significado |
|---|---|
| **Notícia** | Publicação do museu com título, resumo, texto, imagem de capa, categoria, autor e data de publicação |
| **Categoria** | Assunto que agrupa notícias (ex.: Exposições, Eventos, Acervo, Comunidade, Oficinas) |
| **Situação** | Estado da notícia no ciclo de vida: **Rascunho** (em elaboração), **Publicada** (visível no feed) ou **Arquivada** (retirada do feed, mas mantida no banco) |
| **Destaque** | Marcação que coloca uma notícia publicada no topo do feed |
| **Feed** | Listagem pública das notícias publicadas |
| **CRUD** | Inserir, consultar, alterar e excluir registros |

### 1.4 Referências
- Enunciado do trabalho final: `Trab_Final_Museu.pdf`
- Protótipo das telas: pasta `Prototipo/`
- Modelo conceitual e lógico do banco: `docs/der-conceitual.puml` e `docs/modelo-logico.puml`
- Script do banco: `sql/museu_noticias.sql`

---

## 2. Descrição geral

### 2.1 Perspectiva do produto
O módulo é um sistema novo, que complementa o sistema de acervo já existente no museu. Ele é independente: tem banco de dados próprio (`museu_noticias`) e não troca dados com o sistema de acervo.

### 2.2 Atores
| Ator | Quem é | O que faz no sistema |
|---|---|---|
| **Equipe do museu** | Funcionários responsáveis pela comunicação | Mantém categorias e notícias; decide o que é publicado, arquivado e destacado |
| **Leitor** | Pesquisadores e comunidade negra santa-mariense | Consulta o feed, busca e filtra notícias, lê a notícia completa |

A equipe do museu também pode fazer tudo o que o leitor faz.

### 2.3 Restrições
- Desenvolvimento exclusivamente em Java, com interface em JavaFX e dependências gerenciadas pelo Maven.
- Banco de dados MySQL, acessado via JDBC com `PreparedStatement`.
- Credenciais do banco fora do código-fonte.
- Código publicado em repositório público no GitHub.
- Equipe de até 4 integrantes; apresentação em 09/12/2026.

### 2.4 Premissas
- O computador onde o sistema roda tem Java 17 ou superior e acesso a um servidor MySQL 8.
- As imagens de capa são arquivos PNG ou JPG guardados no próprio computador. O banco registra o caminho do arquivo.

---

## 3. Requisitos funcionais

Prioridade: **E** = essencial (exigido pelo enunciado) · **D** = desejável (proposto pela equipe).

### 3.1 Categorias
| ID | Requisito | Prioridade |
|---|---|---|
| RF01 | O sistema deve permitir cadastrar uma categoria informando o nome. | E |
| RF02 | O sistema deve permitir editar o nome de uma categoria. | E |
| RF03 | O sistema deve permitir excluir uma categoria, após confirmação do usuário. | E |
| RF04 | O sistema deve listar as categorias cadastradas em ordem alfabética. | E |

### 3.2 Notícias
| ID | Requisito | Prioridade |
|---|---|---|
| RF05 | O sistema deve permitir cadastrar uma notícia com título, resumo, texto, imagem de capa, categoria, autor, data de publicação, situação e destaque. | E |
| RF06 | O sistema deve permitir editar todos os dados de uma notícia. | E |
| RF07 | O sistema deve permitir excluir uma notícia, após confirmação do usuário. | E |
| RF08 | O sistema deve listar todas as notícias, da mais nova para a mais antiga, com filtro por situação. | E |
| RF09 | O sistema deve permitir definir a situação da notícia como Rascunho, Publicada ou Arquivada. | E |
| RF10 | O sistema deve permitir marcar e desmarcar uma notícia como destaque. | E |
| RF11 | O sistema deve permitir escolher uma imagem de capa (PNG ou JPG), mostrar a pré-visualização e remover a imagem. | E |

### 3.3 Feed
| ID | Requisito | Prioridade |
|---|---|---|
| RF12 | O sistema deve exibir no feed somente as notícias publicadas, da mais recente para a mais antiga. | E |
| RF13 | O sistema deve exibir as notícias em destaque no topo do feed, separadas das demais. | E |
| RF14 | O sistema deve permitir buscar notícias por palavra-chave no título, no resumo e no texto. | E |
| RF15 | O sistema deve permitir filtrar o feed por categoria. | E |
| RF16 | O sistema deve permitir limpar a busca e o filtro de uma só vez. | D |
| RF17 | O sistema deve exibir a notícia completa ao selecionar um cartão do feed, com opção de voltar ao feed. | E |
| RF18 | O sistema deve informar quando nenhuma notícia for encontrada. | D |

---

## 4. Requisitos não funcionais

| ID | Categoria | Requisito |
|---|---|---|
| RNF01 | Tecnologia | O sistema deve ser desenvolvido em Java 17 ou superior, com JavaFX 21 e Maven. |
| RNF02 | Tecnologia | Os dados devem ser armazenados em MySQL 8. |
| RNF03 | Segurança | Todo acesso ao banco deve usar `PreparedStatement`, sem concatenar no SQL valores digitados pelo usuário. |
| RNF04 | Segurança | As credenciais do banco devem ficar no arquivo `db.properties`, fora do código e fora do repositório. O repositório deve conter o modelo `db.properties.example`. |
| RNF05 | Manutenibilidade | O código deve ser organizado em camadas: `model`, `view`, `controller` e `dao`. Deve aplicar encapsulamento, herança, polimorfismo e classes abstratas onde fizer sentido. |
| RNF06 | Integridade | O banco deve garantir as regras de dados com `NOT NULL`, `UNIQUE`, `CHECK` e chave estrangeira, mesmo que a validação da interface falhe. |
| RNF07 | Usabilidade | A interface deve estar em português, exibir mensagens de erro e sucesso claras e pedir confirmação antes de qualquer exclusão. |
| RNF08 | Usabilidade | A busca não deve diferenciar maiúsculas de minúsculas nem letras acentuadas ("exposicao" encontra "Exposição"). |
| RNF09 | Portabilidade | O sistema deve rodar em Linux e Windows a partir do código-fonte, seguindo as instruções do `README.md`. |
| RNF10 | Implantação | O repositório deve conter o script SQL de criação do banco com carga inicial de categorias e notícias de exemplo. |

---

## 5. Regras de negócio

| ID | Regra |
|---|---|
| RN01 | Somente notícias com situação **Publicada** aparecem no feed. Rascunhos e arquivadas aparecem apenas na tela de gerenciamento. |
| RN02 | Uma notícia publicada precisa de data de publicação. Se a equipe publicar sem informar a data, o sistema usa a data atual. |
| RN03 | Toda notícia nova começa como **Rascunho**. |
| RN04 | Toda notícia pertence a exatamente uma categoria. |
| RN05 | O nome da categoria é obrigatório, tem no máximo 50 caracteres e não pode se repetir. |
| RN06 | Uma categoria que possui notícias não pode ser excluída. |
| RN07 | Título (até 150 caracteres), resumo (até 300), texto e autor (até 100) são obrigatórios. Imagem de capa e destaque são opcionais. |
| RN08 | O feed é ordenado pela data de publicação, da mais recente para a mais antiga. Em caso de empate, a notícia cadastrada por último aparece primeiro. |

---

## 6. Casos de uso

### 6.1 Diagrama
Arquivo: `docs/casos-de-uso.puml`.

| ID | Caso de uso | Ator principal | Requisitos |
|---|---|---|---|
| UC01 | Manter categorias | Equipe do museu | RF01–RF04 |
| UC02 | Cadastrar notícia | Equipe do museu | RF05, RF09–RF11 |
| UC03 | Editar notícia | Equipe do museu | RF06, RF08–RF11 |
| UC04 | Excluir notícia | Equipe do museu | RF07, RF08 |
| UC05 | Consultar feed | Leitor | RF12, RF13, RF18 |
| UC06 | Buscar e filtrar notícias | Leitor | RF14–RF16, RF18 |
| UC07 | Visualizar notícia completa | Leitor | RF17 |

### 6.2 Especificações

#### UC01 — Manter categorias
- **Ator:** Equipe do museu
- **Objetivo:** cadastrar, editar e excluir categorias de notícias.
- **Pré-condição:** banco de dados disponível.
- **Pós-condição:** a lista de categorias está atualizada no banco e disponível nas telas de notícias e no feed.

**Fluxo principal: cadastrar**
1. O ator abre a aba **Categorias**.
2. O sistema lista as categorias em ordem alfabética.
3. O ator clica em **Novo**, digita o nome e clica em **Salvar**.
4. O sistema valida o nome (RN05), grava a categoria, atualiza a lista e exibe "Categoria salva.".

**Fluxo alternativo A1: editar**
1. No passo 3, o ator seleciona uma categoria na tabela.
2. O sistema preenche o campo com o nome atual.
3. O ator altera o nome e clica em **Salvar**. O fluxo segue no passo 4.

**Fluxo alternativo A2: excluir**
1. O ator seleciona uma categoria e clica em **Excluir**.
2. O sistema pede confirmação.
3. O ator confirma. O sistema exclui a categoria e exibe "Categoria excluída.".

**Exceções**
- **E1. Nome vazio ou maior que 50 caracteres:** o sistema exibe a mensagem e não grava.
- **E2. Nome repetido:** o sistema exibe "já existe uma categoria com esse nome" e não grava.
- **E3. Categoria com notícias (A2):** o sistema exibe "existem notícias nessa categoria" e não exclui (RN06).
- **E4. Excluir sem seleção:** o sistema pede para selecionar uma categoria.
- **E5. Confirmação negada (A2):** nada é excluído.

#### UC02 — Cadastrar notícia
- **Ator:** Equipe do museu
- **Objetivo:** registrar uma nova notícia.
- **Pré-condição:** existe ao menos uma categoria cadastrada.
- **Pós-condição:** a notícia está gravada. Se estiver publicada, aparece no feed.

**Fluxo principal**
1. O ator abre a aba **Notícias** e clica em **Novo**.
2. O sistema limpa o formulário, com a situação em **Rascunho** (RN03).
3. O ator preenche título, categoria, autor, resumo e texto.
4. Opcionalmente, o ator escolhe a imagem de capa, define a situação e a data de publicação e marca **Destaque**.
5. O ator clica em **Salvar**.
6. O sistema valida os dados (RN07), grava a notícia, atualiza a tabela e exibe "Notícia salva.".

**Fluxo alternativo A1: escolher imagem de capa**
1. No passo 4, o ator clica em **Escolher imagem…**.
2. O sistema abre o seletor de arquivos, filtrando PNG e JPG.
3. O ator escolhe o arquivo e o sistema mostra a pré-visualização.
4. Para desfazer, o ator clica em **Remover imagem**.

**Fluxo alternativo A2: publicar sem data**
1. No passo 4, o ator escolhe **Publicada** e deixa a data vazia.
2. No passo 6, o sistema preenche a data de publicação com a data atual (RN02).

**Exceções**
- **E1. Campo obrigatório vazio ou acima do limite:** o sistema exibe a mensagem correspondente e não grava.
- **E2. Falha no banco:** o sistema exibe "Erro no banco" com o motivo.

#### UC03 — Editar notícia
- **Ator:** Equipe do museu
- **Objetivo:** alterar uma notícia, inclusive para publicar, arquivar ou destacar.
- **Pré-condição:** a notícia existe.
- **Pós-condição:** os dados estão atualizados. A presença da notícia no feed segue a nova situação (RN01).

**Fluxo principal**
1. O ator abre a aba **Notícias**.
2. Opcionalmente, o ator filtra a tabela por situação.
3. O ator seleciona a notícia na tabela.
4. O sistema preenche o formulário com os dados atuais.
5. O ator altera os campos desejados, por exemplo muda a situação para **Publicada** e marca **Destaque**.
6. O ator clica em **Salvar**.
7. O sistema valida, grava e exibe "Notícia salva.".

**Fluxo alternativo A1: arquivar**
1. No passo 5, o ator muda a situação para **Arquivada**.
2. Após salvar, a notícia deixa de aparecer no feed, mas continua no banco.

**Exceções:** as mesmas do UC02.

#### UC04 — Excluir notícia
- **Ator:** Equipe do museu
- **Pré-condição:** a notícia existe.
- **Pós-condição:** a notícia é removida do banco.

**Fluxo principal**
1. O ator seleciona a notícia na tabela da aba **Notícias** e clica em **Excluir**.
2. O sistema pede confirmação, mostrando o título.
3. O ator confirma.
4. O sistema exclui a notícia e exibe "Notícia excluída.".

**Exceções**
- **E1. Nenhuma notícia selecionada:** o sistema pede para selecionar uma.
- **E2. Confirmação negada:** nada é excluído.

#### UC05 — Consultar feed
- **Ator:** Leitor
- **Objetivo:** acompanhar as notícias publicadas pelo museu.
- **Pré-condição:** banco de dados disponível.

**Fluxo principal**
1. O ator abre o sistema; a aba **Feed** é a tela inicial.
2. O sistema exibe as notícias publicadas em destaque em uma faixa no topo.
3. Abaixo, o sistema exibe as demais publicadas em cartões, da mais recente para a mais antiga (RN01, RN08). Cada cartão mostra categoria, título, resumo, autor, data e capa.

**Fluxo alternativo A1: sem destaques**
1. Se nenhuma notícia publicada estiver em destaque, o sistema oculta a faixa de destaques.

**Exceções**
- **E1. Nenhuma notícia publicada:** o sistema exibe "Nenhuma notícia encontrada.".
- **E2. Falha no banco:** o sistema exibe "Erro no banco" com o motivo.

#### UC06 — Buscar e filtrar notícias
- **Ator:** Leitor
- **Pré-condição:** o ator está no feed (UC05).

**Fluxo principal**
1. O ator digita uma palavra-chave e clica em **Buscar**, ou escolhe uma categoria no filtro.
2. O sistema atualiza o feed mostrando apenas as notícias publicadas que contêm a palavra no título, no resumo ou no texto (RNF08) e que pertencem à categoria escolhida.

**Fluxo alternativo A1: limpar**
1. O ator clica em **Limpar**.
2. O sistema apaga a palavra-chave e o filtro e volta ao feed completo.

**Exceções**
- **E1. Nenhum resultado:** o sistema exibe "Nenhuma notícia encontrada.".

#### UC07 — Visualizar notícia completa
- **Ator:** Leitor
- **Pré-condição:** o ator está no feed (UC05).

**Fluxo principal**
1. O ator clica em um cartão do feed.
2. O sistema exibe a notícia completa: categoria, título, autor, data de publicação, imagem de capa, resumo e texto.
3. O ator clica em **Voltar** e o sistema retorna ao feed.

---

## 7. Fora do escopo desta versão

| Item | Motivo |
|---|---|
| Cadastro de usuários, login/logout, senha com hash e perfis (administrador, editor, leitor) | Etapa indicada pelo professor como opcional. ⚠ _Confirmar por escrito antes da entrega._ Sem login, a separação entre equipe e leitor é só de papel: as três abas ficam acessíveis a quem usa o sistema. |
| Comentários, curtidas, notícias salvas, agenda de eventos, notificações | Funcionalidades extras sugeridas pelo enunciado e não priorizadas. |
| Integração com o sistema de acervo existente | O módulo tem banco próprio e funciona de forma independente. |
| Cópia da imagem de capa para dentro do sistema | O banco guarda o caminho do arquivo; a capa só aparece no computador onde foi cadastrada. |

---

## 8. Rastreabilidade

| Requisito | Caso de uso | Tela | Classes principais |
|---|---|---|---|
| RF01–RF04 | UC01 | `GerenciarCategorias.fxml` | `GerenciarCategoriasController`, `Categoria`, `CategoriaDAO` |
| RF05–RF11 | UC02, UC03, UC04 | `GerenciarNoticias.fxml` | `GerenciarNoticiasController`, `Noticia`, `NoticiaDAO` |
| RF12, RF13, RF18 | UC05 | `Feed.fxml`, `CardNoticia.fxml`, `CardDestaque.fxml` | `FeedController`, `CardNoticiaController`, `NoticiaDAO.listarFeed` |
| RF14–RF16 | UC06 | `Feed.fxml` | `FeedController`, `NoticiaDAO.listarFeed` |
| RF17 | UC07 | `NoticiaDetalhe.fxml` | `NoticiaDetalheController` |
| RNF03 | — | — | `CategoriaDAO`, `NoticiaDAO` |
| RNF04 | — | — | `Conexao`, `db.properties.example` |
| RNF06, RN04–RN06 | — | — | `sql/museu_noticias.sql` |
