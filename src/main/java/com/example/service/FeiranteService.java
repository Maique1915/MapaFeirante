package com.example.service;

import com.example.dao.FeiranteDAO;
import com.example.model.Feirante;

import java.util.List;

public class FeiranteService {

    private FeiranteDAO feiranteDAO;

    public FeiranteService() {
        this.feiranteDAO = new FeiranteDAO();
    }

    public void addFeirante(Feirante feirante) {
        // Adicionar validações de negócio aqui, se necessário
        feiranteDAO.insertFeirante(feirante);
    }

    public void updateFeirante(Feirante feirante) {
        // Adicionar validações de negócio aqui, se necessário
        feiranteDAO.updateFeirante(feirante);
    }

    public void deleteFeirante(int id) {
        feiranteDAO.deleteFeirante(id);
    }

    public Feirante getFeiranteById(int id) {
        return feiranteDAO.getFeiranteById(id);
    }

    public Feirante getFeiranteByCgm(String cgm) {
        return feiranteDAO.getFeiranteByCgm(cgm);
    }

    public Feirante getFeiranteByNome(String nome) {
        return feiranteDAO.getFeiranteByNome(nome);
    }

    public List<Feirante> getAllFeirantes() {
        return feiranteDAO.getAllFeirantes();
    }
}