package com.example.model;

public class Produtos {
    private int id;
    private String nome;

    public Produtos() {
    }

    public Produtos(int id, String nome) {
        this.id = id;
        this.nome = nome;
        validate();
    }

    private void validate() {
        if (id <= 0) {
            throw new IllegalArgumentException("ID do Produto deve ser um número positivo.");
        }
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do Produto não pode ser vazio.");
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
        return "Produtos{" +
               "id=" + id +
               ", nome='" + nome + " " +
               "}";
    }
}
