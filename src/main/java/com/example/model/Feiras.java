package com.example.model;

public class Feiras {
    private int id;
    private String nome;
    private String local;
    private String data;

    public Feiras() {
    }

    public Feiras(int id, String nome, String local, String data) {
        this.id = id;
        this.nome = nome;
        this.local = local;
        this.data = data;
        validate();
    }

    public Feiras(String nome, String local, String data) {
        this.nome = nome;
        this.local = local;
        this.data = data;
        validateNewFeira();
    }

    private void validate() {
        if (id <= 0) {
            throw new IllegalArgumentException("ID da Feira deve ser um número positivo.");
        }
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome da Feira não pode ser vazio.");
        }
        if (local == null || local.trim().isEmpty()) {
            throw new IllegalArgumentException("Local da Feira não pode ser vazio.");
        }
        if (data == null || data.trim().isEmpty()) {
            throw new IllegalArgumentException("Data da Feira não pode ser vazia.");
        }
    }

    private void validateNewFeira() {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome da Feira não pode ser vazio.");
        }
        if (local == null || local.trim().isEmpty()) {
            throw new IllegalArgumentException("Local da Feira não pode ser vazio.");
        }
        if (data == null || data.trim().isEmpty()) {
            throw new IllegalArgumentException("Data da Feira não pode ser vazia.");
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

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return "Feiras{" +
               "id=" + id +
               ", nome='" + nome + "'" +
               ", local='" + local + "'" +
               ", data='" + data + "'" +
               "}";
    }
}
