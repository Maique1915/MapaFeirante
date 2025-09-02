package com.example.model;

public class FeiranteProduto {
    private int id;
    private int feiranteId;
    private int produto_id;

    public FeiranteProduto() {
    }

    public FeiranteProduto(int id, int feiranteId, int produto_id) {
        this.id = id;
        this.feiranteId = feiranteId;
        this.produto_id = produto_id;
        validate();
    }

    private void validate() {
        if (id <= 0) {
            throw new IllegalArgumentException("ID da Associação Feirante-Produto deve ser um número positivo.");
        }
        if (feiranteId <= 0) {
            throw new IllegalArgumentException("ID do Feirante deve ser um número positivo.");
        }
        if (produto_id <= 0) {
            throw new IllegalArgumentException("ID do Produto deve ser um número positivo.");
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getFeiranteId() {
        return feiranteId;
    }

    public void setFeiranteId(int feiranteId) {
        this.feiranteId = feiranteId;
    }

    public int getProduto_id() {
        return produto_id;
    }

    public void setProduto_id(int produto_id) {
        this.produto_id = produto_id;
    }

    @Override
    public String toString() {
        return "FeiranteProduto{" +
               "id=" + id +
               ", feiranteId=" + feiranteId +
               ", produto_id=" + produto_id +
               '}';
    }
}
