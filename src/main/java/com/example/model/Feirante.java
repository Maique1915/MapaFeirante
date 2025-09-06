package com.example.model;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.LongProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public final class Feirante {
    private final IntegerProperty id;
    private final LongProperty cgm;
    private final StringProperty nome;
    private final StringProperty contato;
    private final StringProperty donoNumero;

    public Feirante() {
        this.id = new SimpleIntegerProperty();
        this.cgm = new SimpleLongProperty();
        this.nome = new SimpleStringProperty();
        this.contato = new SimpleStringProperty();
        this.donoNumero = new SimpleStringProperty();
    }

    public Feirante(int id, long cgm, String nome, String contato, String donoNumero) {
        this();
        setId(id); // Define o ID
        setCgm(cgm);
        setNome(nome);
        setContato(contato);
        setDonoNumero(donoNumero);
    }

    // Getters e Setters para o novo campo ID
    public int getId() { return id.get(); }
    public IntegerProperty idProperty() { return id; }
    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido. Deve ser um número positivo.");
        }
        this.id.set(id);
    }

    public long getCgm() { return cgm.get(); }
    public LongProperty cgmProperty() { return cgm; }
    public void setCgm(long cgm) {
        if (cgm <= 0) {
            throw new IllegalArgumentException("CGM inválido. Deve ser um número positivo.");
        }else if (cgm <10000 || cgm > 9999999) {
            throw new IllegalArgumentException(cgm+"CGM inválido. Deve ser ter entre 5 e 7 dígitos.");
        }
        this.cgm.set(cgm);
    }

    public String getNome() { return nome.get(); }
    public StringProperty nomeProperty() { return nome; }
    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome não pode ser vazio.");
        }
        this.nome.set(nome);
    }

    public String getContato() { return contato.get(); }
    public StringProperty contatoProperty() { return contato; }
    public void setContato(String contato) { this.contato.set(contato); }

    public String getDonoNumero() { return donoNumero.get(); }
    public StringProperty donoNumeroProperty() { return donoNumero; }
    public void setDonoNumero(String donoNumero) { this.donoNumero.set(donoNumero); }

    @Override
    public String toString() {
        return getNome()+" (CGM: "+getCgm()+")";
    }
}