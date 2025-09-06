package com.example.model;

public class FeiranteBanca {
    private int feiranteId;
    private int bancaId;

    public FeiranteBanca(int feiranteId, int bancaId) {
        this.feiranteId = feiranteId;
        this.bancaId = bancaId;
    }

    public int getFeiranteId() {
        return feiranteId;
    }

    public void setFeiranteId(int feiranteId) {
        this.feiranteId = feiranteId;
    }

    public int getBancaId() {
        return bancaId;
    }

    public void setBancaId(int bancaId) {
        this.bancaId = bancaId;
    }
}