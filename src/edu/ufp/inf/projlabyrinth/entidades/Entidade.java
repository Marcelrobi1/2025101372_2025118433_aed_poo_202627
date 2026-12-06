package edu.ufp.inf.projlabyrinth.entidades;

public abstract class Entidade {
    private final int id;
    private String nome;

    protected Entidade(int id, String nome) {
        if (id < 0) throw new IllegalArgumentException("O id não pode ser negativo");
        if (nome == null || nome.isBlank()) throw new IllegalArgumentException("O nome não pode ser vazio");
        this.id = id;
        this.nome = nome;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }

    public void setNome(String nome) {
        if (nome == null ||  nome.isBlank()) throw new IllegalArgumentException("O nome não pode ser vazio ou nulo ");
        this.nome = nome;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        return id == ((Entidade) o).id;
    }

    @Override
    public int hashCode() { return Integer.hashCode(id); }
}