package com.example.service;

import com.example.dao.FeiranteFeiraDAO;
import com.example.model.FeiranteFeira;

import java.util.List;

public class FeiranteFeiraService {

    private FeiranteFeiraDAO feiranteFeiraDAO;

    public FeiranteFeiraService() {
        this.feiranteFeiraDAO = new FeiranteFeiraDAO();
    }

    public void addFeiranteFeira(FeiranteFeira feiranteFeira) {
        // Adicionar validações de negócio aqui, se necessário
        feiranteFeiraDAO.insertFeiranteFeira(feiranteFeira);
    }

    public void updateFeiranteFeira(FeiranteFeira feiranteFeira) {
        // Adicionar validações de negócio aqui, se necessário
        feiranteFeiraDAO.updateFeiranteFeira(feiranteFeira);
    }

    public void deleteFeiranteFeira(int id) {
        feiranteFeiraDAO.deleteFeiranteFeira(id);
    }

    public FeiranteFeira getFeiranteFeiraById(int id) {
        return feiranteFeiraDAO.getFeiranteFeiraById(id);
    }

    public List<FeiranteFeira> getAllFeiranteFeiras() {
        return feiranteFeiraDAO.getAllFeiranteFeiras();
    }
}
