package com.example.model;

public class FeiranteBancaView {
    private final Feirante feirante;
    private final Bancas banca;
    private final Feiras feira;
    private final Secoes secao;

    public FeiranteBancaView(Feirante feirante, Bancas banca, Feiras feira, Secoes secao) {
        this.feirante = feirante;
        this.banca = banca;
        this.feira = feira;
        this.secao = secao;
    }

    public Feirante getFeirante() {
        return feirante;
    }

    public Bancas getBanca() {
        return banca;
    }

    public Feiras getFeira() {
        return feira;
    }

    public Secoes getSecao() {
        return secao;
    }

    public String getCompositeId() {
        return feirante.getId() + "-" + banca.getId();
    }
}