package com.example.model;

public class Feiras {
    private int id;
    private String nome;

    public Feiras() {
    }

    public Feiras(int id, String nome) {
        this.id = id;
        this.nome = nome;
        validate();
    }

    public Feiras(String nome) {
        this.nome = nome;
        validateNewFeira();
    }

    private void validate() {
        if (id <= 0) {
            throw new IllegalArgumentException("ID da Feira deve ser um número positivo.");
        }
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome da Feira não pode ser vazio.");
        }
    }

    private void validateNewFeira() {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome da Feira não pode ser vazio.");
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return "Feiras{" +
               "id=" + id +
               ", nome='" + nome + "'" +
               "}";
    }
}
