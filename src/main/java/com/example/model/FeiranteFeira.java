package com.example.model;

public class FeiranteFeira {
    private int idFeiranteFeira;
    private int feiranteId;
    private int idFeira;

    public FeiranteFeira() {
    }

    public FeiranteFeira(int idFeiranteFeira, int feiranteId, int idFeira) {
        this.idFeiranteFeira = idFeiranteFeira;
        this.feiranteId = feiranteId;
        this.idFeira = idFeira;
        validate();
    }

    public FeiranteFeira(int feiranteId, int idFeira) {
        this.feiranteId = feiranteId;
        this.idFeira = idFeira;
        validateNewFeiranteFeira();
    }

    private void validate() {
        if (idFeiranteFeira <= 0) {
            throw new IllegalArgumentException("ID da Associação Feirante-Feira deve ser um número positivo.");
        }
        if (feiranteId <= 0) {
            throw new IllegalArgumentException("ID do Feirante deve ser um número positivo.");
        }
        if (idFeira <= 0) {
            throw new IllegalArgumentException("ID da Feira deve ser um número positivo.");
        }
    }

    private void validateNewFeiranteFeira() {
        if (feiranteId <= 0) {
            throw new IllegalArgumentException("ID do Feirante deve ser um número positivo.");
        }
        if (idFeira <= 0) {
            throw new IllegalArgumentException("ID da Feira deve ser um número positivo.");
        }
    }

    public int getIdFeiranteFeira() {
        return idFeiranteFeira;
    }

    public void setIdFeiranteFeira(int idFeiranteFeira) {
        this.idFeiranteFeira = idFeiranteFeira;
    }

    public int getFeiranteId() {
        return feiranteId;
    }

    public void setFeiranteId(int feiranteId) {
        this.feiranteId = feiranteId;
    }

    public int getIdFeira() {
        return idFeira;
    }

    public void setIdFeira(int idFeira) {
        this.idFeira = idFeira;
    }

    @Override
    public String toString() {
        return "FeiranteFeira{" +
               "idFeiranteFeira=" + idFeiranteFeira +
               ", feiranteId=" + feiranteId +
               ", idFeira=" + idFeira +
               "}";
    }
}
