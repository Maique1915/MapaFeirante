package com.example.service;

import com.example.dao.BancasDAO;
import com.example.model.Bancas;

import java.util.List;

public class BancasService {

    private BancasDAO bancasDAO;

    public BancasService() {
        this.bancasDAO = new BancasDAO();
    }

    public void addBancas(Bancas banca) {
        // Adicionar validações de negócio aqui, se necessário
        bancasDAO.insertBancas(banca);
    }

    public void updateBancas(Bancas banca) {
        // Adicionar validações de negócio aqui, se necessário
        bancasDAO.updateBancas(banca);
    }

    public void deleteBancas(int id) {
        bancasDAO.deleteBancas(id);
    }

    public Bancas getBancasById(int id) {
        return bancasDAO.getBancasById(id);
    }

    public List<Bancas> getAllBancas() {
        return bancasDAO.getAllBancas();
    }
}
