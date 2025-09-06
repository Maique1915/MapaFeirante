package com.example.service;

import java.sql.SQLException;
import java.util.List;

import com.example.dao.SecoesDAO;
import com.example.model.Secoes;

public class SecoesService {

    private static final SecoesDAO secoesDAO = new SecoesDAO();

    public static void addSecoes(Secoes secao) {
        try {
            // Adicionar validações de negócio aqui, se necessário
            secoesDAO.insert(secao);
        } catch (SQLException e) {
            throw new RuntimeException("Error adding section: " + e.getMessage(), e);
        }
    }

    public static void updateSecoes(Secoes secao) {
        try {
            secao.validateForUpdate();
            secoesDAO.update(secao);
        } catch (SQLException e) {
            throw new RuntimeException("Error updating section: " + e.getMessage(), e);
        }
    }

    public static void deleteSecoes(int id) {
        try {
            secoesDAO.delete(id);
        } catch (SQLException e) {
            throw new RuntimeException("Error deleting section: " + e.getMessage(), e);
        }
    }

    public static Secoes getSecoesById(int id) {
        try {
            return secoesDAO.getById(id);
        } catch (SQLException e) {
            throw new RuntimeException("Error getting section by ID: " + e.getMessage(), e);
        }
    }

    public static List<Secoes> getAllSecoes() {
        try {
            return secoesDAO.getAll();
        } catch (SQLException e) {
            throw new RuntimeException("Error getting all sections: " + e.getMessage(), e);
        }
    }
}
