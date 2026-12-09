# Roteiro: 5 minutos

**Divisão:** cerca de 3 min de slides + 2 min de sistema rodando. Cada slide tem uma ou duas frases.

## Slides (~3 min)

1. **Capa:** "Somos [nomes]. Fizemos o módulo de notícias do Museu Treze de Maio: a equipe publica notícias e o público lê num feed."
2. **O que faz:** "Três partes: categorias, notícias (rascunho, publicada ou arquivada, com destaque) e o feed, que mostra só as publicadas, com busca e filtro."
3. **Tecnologias:** "Java 17, JavaFX com telas FXML feitas no Scene Builder, Maven, MySQL acessado por JDBC, desenvolvido no IntelliJ e com o código no GitHub."
4. **Camadas:** "A tela (view) chama o controller, o controller valida usando o model e chama o DAO, e o DAO faz o SQL no MySQL. A tela nunca fala direto com o banco."
5. **Casos de uso:** "A equipe do museu cuida de categorias e notícias; o leitor consulta o feed, busca e abre a notícia." (UC = *Use Case*, caso de uso.)
6. **DER:** "Uma notícia pertence a uma categoria; uma categoria tem várias notícias."
7. **Modelo lógico:** "Duas tabelas. O próprio banco garante as regras: nome único, situação válida e chave estrangeira."
8. **Herança (o professor avalia POO):**
   - **Encapsulamento:** atributos `private`, acesso por get e set.
   - **Herança:** `Categoria` e `Noticia` herdam de `Entidade`, que tem o `id`.
   - **Polimorfismo:** cada classe tem o seu próprio `validar()`.
   - **Classe abstrata:** `CadastroController` obriga as telas de cadastro a terem Novo, Salvar e Excluir.
9. **onSalvar:** "Monta o objeto, valida e decide pelo `isNova()`: id 0 vai para inserir, senão para editar."
10. **listarFeed:** "Os `?` são parâmetros: o que o usuário digita nunca entra direto no SQL, e isso evita SQL Injection. Só vêm notícias publicadas, das mais novas para as mais antigas."
11. **Montando o feed:** "Para cada notícia cria um cartão: destaque vai para o topo, o resto para a lista."
12. **Cartões:** "Os dois tipos de cartão reaproveitam o mesmo controller."
13. **Obrigado** → "Agora funcionando."

## Sistema rodando (~2 min)

1. **Feed:** o destaque aparece no topo e a notícia arquivada não aparece.
2. **Notícias → Novo:** preencher, escolher a capa e salvar como **Rascunho**. No feed ela ainda não aparece.
3. Editar a mesma notícia: **Publicada + Destaque** → Salvar. Ela vai para o topo do feed.
4. **Buscar** "livros", depois **Limpar**, depois **clicar no cartão** para abrir a notícia completa.
5. Se der tempo: **excluir a categoria "Acervo"**. O sistema bloqueia porque ela tem notícia.

**Plano B:** o vídeo `apresentacao/video-demonstracao.mp4`.

## Se o professor perguntar

- **SQL Injection?** `PreparedStatement` com `?` em todo acesso ao banco.
- **Senha do banco?** Fica no `db.properties`, que está fora do GitHub; o repositório só tem o modelo `.example`.
- **Novo ou edição?** O `isNova()` olha se o `id` é 0.
- **Por que a classe `Main`?** A Java não inicia direto uma classe que estende `Application` (a `App`) quando o JavaFX vem pelo Maven.
- **Login e usuários?** ⚠️ Não foi implementado. Combinem essa resposta antes e não digam que existe.
