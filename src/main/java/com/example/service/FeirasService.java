package com.example.service;

import com.example.dao.FeirasDAO;
import com.example.model.Feiras;

import java.util.List;

public class FeirasService {

    private FeirasDAO feirasDAO;

    public FeirasService() {
        this.feirasDAO = new FeirasDAO();
    }

    public void addFeiras(Feiras feira) {
        // Adicionar validações de negócio aqui, se necessário
        feirasDAO.insertFeiras(feira);
    }

    public void updateFeiras(Feiras feira) {
        // Adicionar validações de negócio aqui, se necessário
        feirasDAO.updateFeiras(feira);
    }

    public void deleteFeiras(int id) {
        feirasDAO.deleteFeiras(id);
    }

    public Feiras getFeirasById(int id) {
        return feirasDAO.getFeirasById(id);
    }

    public List<Feiras> getAllFeiras() {
        return feirasDAO.getAllFeiras();
    }
}
