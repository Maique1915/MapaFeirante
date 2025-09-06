package com.example.model;

public final class Bancas {
    private int id;
    private int numero;
    
    private int secao_id;
    private int feira_id;

    private String feiraNome;
    private String secaoNome;

    public Bancas() {}

    public Bancas(int id, int numero, int secao_id, int feira_id) {
        this.id = id;
        setNumero(numero);
        setSecao_id(secao_id);
        setFeira_id(feira_id);
    }

    public Bancas(int id, int numero, int secao_id, int feira_id, String feiraNome, String secaoNome) {
        this(id, numero, secao_id, feira_id);
        this.feiraNome = feiraNome;
        this.secaoNome = secaoNome;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <= 0)
            throw new IllegalArgumentException("O id da Banca deve ser um número positivo.");
        this.id = id;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        if (numero <= 0)
            throw new IllegalArgumentException("Número da Banca deve ser um número positivo.");
        this.numero = numero;
    }

    public int getSecao_id() {
        return secao_id;
    }

    public void setSecao_id(int secao_id) {
        if (secao_id <= 0)
            throw new IllegalArgumentException("A Seção da Banca deve ser selecionada.");
        this.secao_id = secao_id;
    }

    public int getFeira_id() {
        return feira_id;
    }

    public void setFeira_id(int feira_id) {
        if (feira_id <= 0)
            throw new IllegalArgumentException("A Feira da Banca deve ser selecionada.");
        this.feira_id = feira_id;
    }

    public String getFeiraNome() {
        return feiraNome;
    }

    public void setFeiraNome(String feiraNome) {
        this.feiraNome = feiraNome;
    }

    public String getSecaoNome() {
        return secaoNome;
    }

    public void setSecaoNome(String secaoNome) {
        this.secaoNome = secaoNome;
    }

    @Override
    public String toString() {
        return "Nº: "+numero+" ("+feiraNome+" - "+secaoNome+")";
    }
}
