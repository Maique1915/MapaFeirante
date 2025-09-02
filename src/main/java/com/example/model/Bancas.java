package com.example.model;

public class Bancas {
    private int id;
    private int numero;
    private int feiranteId;
    private int secao_id;
    private int feira_id;

    public Bancas() {
    }

    public Bancas(int id, int numero, int feiranteId, int secao_id, int feira_id) {
        this.id = id;
        this.numero = numero;
        this.feiranteId = feiranteId;
        this.secao_id = secao_id;
        this.feira_id = feira_id;
        validate();
    }

    private void validate() {
        if (id <= 0) {
            throw new IllegalArgumentException("ID da Banca deve ser um número positivo.");
        }
        if (numero <= 0) {
            throw new IllegalArgumentException("Número da Banca deve ser um número positivo.");
        }
        if (feiranteId <= 0) {
            throw new IllegalArgumentException("ID do Feirante da Banca deve ser um número positivo.");
        }
        if (secao_id <= 0) {
            throw new IllegalArgumentException("ID da Seção deve ser um número positivo.");
        }
        if (feira_id <= 0) {
            throw new IllegalArgumentException("ID da Feira deve ser um número positivo.");
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public int getFeiranteId() {
        return feiranteId;
    }

    public void setFeiranteId(int feiranteId) {
        this.feiranteId = feiranteId;
    }

    public int getSecao_id() {
        return secao_id;
    }

    public void setSecao_id(int secao_id) {
        this.secao_id = secao_id;
    }

    public int getFeira_id() {
        return feira_id;
    }

    public void setFeira_id(int feira_id) {
        this.feira_id = feira_id;
    }

    @Override
    public String toString() {
        return "Bancas{" +
               "id=" + id +
               ", numero=" + numero +
               ", feiranteId=" + feiranteId +
               ", secao_id=" + secao_id +
               ", feira_id=" + feira_id +
               '}';
    }
}
