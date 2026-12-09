package trab.ufn.museu.model;

import java.time.LocalDate;

public class Noticia extends Entidade {

    public static final String RASCUNHO = "Rascunho";
    public static final String PUBLICADA = "Publicada";
    public static final String ARQUIVADA = "Arquivada";

    private String titulo;
    private String resumo;
    private String texto;
    private String imagem;
    private String situacao = RASCUNHO;
    private boolean destaque;
    private LocalDate dataPublicacao;
    private String autor;
    private Categoria categoria;

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getResumo() {
        return resumo;
    }

    public void setResumo(String resumo) {
        this.resumo = resumo;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public String getImagem() {
        return imagem;
    }

    public void setImagem(String imagem) {
        this.imagem = imagem;
    }

    public String getSituacao() {
        return situacao;
    }

    public void setSituacao(String situacao) {
        this.situacao = situacao;
    }

    public boolean isDestaque() {
        return destaque;
    }

    public void setDestaque(boolean destaque) {
        this.destaque = destaque;
    }

    public LocalDate getDataPublicacao() {
        return dataPublicacao;
    }

    public void setDataPublicacao(LocalDate dataPublicacao) {
        this.dataPublicacao = dataPublicacao;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    @Override
    public void validar() {
        if (titulo == null || titulo.isEmpty()) {
            throw new IllegalArgumentException("Informe o título.");
        }
        if (titulo.length() > 150) {
            throw new IllegalArgumentException("O título pode ter no máximo 150 caracteres.");
        }
        if (resumo == null || resumo.isEmpty()) {
            throw new IllegalArgumentException("Informe o resumo.");
        }
        if (resumo.length() > 300) {
            throw new IllegalArgumentException("O resumo pode ter no máximo 300 caracteres.");
        }
        if (texto == null || texto.isEmpty()) {
            throw new IllegalArgumentException("Informe o texto.");
        }
        if (autor == null || autor.isEmpty()) {
            throw new IllegalArgumentException("Informe o autor.");
        }
        if (autor.length() > 100) {
            throw new IllegalArgumentException("O autor pode ter no máximo 100 caracteres.");
        }
        if (categoria == null) {
            throw new IllegalArgumentException("Selecione a categoria.");
        }
        if (situacao == null) {
            throw new IllegalArgumentException("Selecione a situação.");
        }
        if (situacao.equals(PUBLICADA) && dataPublicacao == null) {
            throw new IllegalArgumentException("Notícia publicada precisa de data de publicação.");
        }
    }
}
