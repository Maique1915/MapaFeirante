package com.example.model;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Feirante {
    private int id;
    private final StringProperty cgm;
    private final StringProperty nome;
    private final StringProperty email;
    private final StringProperty telefone;
    private final StringProperty donoNumero;

    public Feirante() {
        this.cgm = new SimpleStringProperty();
        this.nome = new SimpleStringProperty();
        this.email = new SimpleStringProperty();
        this.telefone = new SimpleStringProperty();
        this.donoNumero = new SimpleStringProperty();
    }

    public Feirante(int id, String cgm, String nome, String email, String telefone, String donoNumero) {
        this.id = id;
        this.cgm = new SimpleStringProperty(cgm);
        this.nome = new SimpleStringProperty(nome);
        this.email = new SimpleStringProperty(email);
        this.telefone = new SimpleStringProperty(telefone);
        this.donoNumero = new SimpleStringProperty(donoNumero);
        validate();
    }

    public Feirante(String cgm, String nome, String email, String telefone, String donoNumero) {
        this.cgm = new SimpleStringProperty(cgm);
        this.nome = new SimpleStringProperty(nome);
        this.email = new SimpleStringProperty(email);
        this.telefone = new SimpleStringProperty(telefone);
        this.donoNumero = new SimpleStringProperty(donoNumero);
        validateNewFeirante();
    }

    private void validate() {
        if (id <= 0) {
            throw new IllegalArgumentException("ID do Feirante deve ser um número positivo.");
        }
        if (nome.get() == null || nome.get().trim().isEmpty()) {
            throw new IllegalArgumentException("Nome não pode ser vazio.");
        }
        if (cgm.get() == null || !cgm.get().matches("\\d{6}")) {
            throw new IllegalArgumentException("CGM inválido. Deve conter exatamente 6 dígitos numéricos.");
        }
        if (email.get() == null || !email.get().contains("@")) {
            throw new IllegalArgumentException("Email inválido.");
        }
    }

    private void validateNewFeirante() {
        if (nome.get() == null || nome.get().trim().isEmpty()) {
            throw new IllegalArgumentException("Nome não pode ser vazio.");
        }
        if (cgm.get() == null || !cgm.get().matches("\\d{6}")) {
            throw new IllegalArgumentException("CGM inválido. Deve conter exatamente 6 dígitos numéricos.");
        }
        if (email.get() == null || !email.get().contains("@")) {
            throw new IllegalArgumentException("Email inválido.");
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCgm() { return cgm.get(); }
    public StringProperty cgmProperty() { return cgm; }
    public void setCgm(String cgm) { this.cgm.set(cgm); }

    public String getNome() { return nome.get(); }
    public StringProperty nomeProperty() { return nome; }
    public void setNome(String nome) { this.nome.set(nome); }

    public String getEmail() { return email.get(); }
    public StringProperty emailProperty() { return email; }
    public void setEmail(String email) { this.email.set(email); }

    public String getTelefone() { return telefone.get(); }
    public StringProperty telefoneProperty() { return telefone; }
    public void setTelefone(String telefone) { this.telefone.set(telefone); }

    public String getDonoNumero() { return donoNumero.get(); }
    public StringProperty donoNumeroProperty() { return donoNumero; }
    public void setDonoNumero(String donoNumero) { this.donoNumero.set(donoNumero); }
}