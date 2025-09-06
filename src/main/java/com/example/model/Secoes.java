package com.example.model;

public class Secoes {
    private int id;
    private String nome;

    public Secoes() {
    }

    public Secoes(int id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public Secoes(String nome) {
        this.nome = nome;
        validateNew();
    }

    private void validateNew() {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome da Seção não pode ser vazio.");
        }
    }

    public void validateForUpdate() {
        if (id <= 0) {
            throw new IllegalArgumentException("ID da Seção deve ser um número positivo para atualização.");
        }
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome da Seção não pode ser vazio.");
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
        return "Secoes{" +
               "id=" + id +
               ", nome='" + nome + " " +
               "}";
    }
}
