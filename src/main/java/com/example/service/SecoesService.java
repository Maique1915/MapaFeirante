package com.example.service;

import com.example.dao.SecoesDAO;
import com.example.model.Secoes;

import java.util.List;

public class SecoesService {

    private SecoesDAO secoesDAO;

    public SecoesService() {
        this.secoesDAO = new SecoesDAO();
    }

    public void addSecoes(Secoes secao) {
        // Adicionar validações de negócio aqui, se necessário
        secoesDAO.insertSecoes(secao);
    }

    public void updateSecoes(Secoes secao) {
        // Adicionar validações de negócio aqui, se necessário
        secoesDAO.updateSecoes(secao);
    }

    public void deleteSecoes(int id) {
        secoesDAO.deleteSecoes(id);
    }

    public Secoes getSecoesById(int id) {
        return secoesDAO.getSecoesById(id);
    }

    public List<Secoes> getAllSecoes() {
        return secoesDAO.getAllSecoes();
    }
}
