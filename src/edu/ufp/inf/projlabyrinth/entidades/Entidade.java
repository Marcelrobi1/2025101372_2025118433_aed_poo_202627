package edu.ufp.inf.projlabyrinth.entidades;

public class Entidade {

    int id;
    String nome;

    public Entidade(int id, String nome) {
        if (id < 0){
            throw new IllegalArgumentException("O ID não pode ser negativo");
        }
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O código da sala não pode ser nulo!");
        }
        this.id = id;
        this.nome = nome;
    }

    public Entidade(int id) {
        if (id < 0){
            throw new IllegalArgumentException("O ID não pode ser negativo");
        }
        this.id = id;
    }

    public int getId() {
        return id;
    }
}
