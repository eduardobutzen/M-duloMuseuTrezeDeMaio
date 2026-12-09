package trab.ufn.museu.model;

public class Categoria extends Entidade {

    private String nome;

    public Categoria() {
    }

    public Categoria(int id, String nome) {
        setId(id);
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public void validar() {
        if (nome == null || nome.isEmpty()) {
            throw new IllegalArgumentException("Informe o nome da categoria.");
        }
        if (nome.length() > 50) {
            throw new IllegalArgumentException("O nome da categoria pode ter no máximo 50 caracteres.");
        }
    }

    @Override
    public String toString() {
        return nome;
    }
}
