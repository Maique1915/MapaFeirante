package com.example.service;

import java.sql.SQLException;
import java.util.List;

import com.example.dao.FeiranteDAO;
import com.example.model.Feirante;

public class FeiranteService {

    private static final FeiranteDAO feiranteDAO = new FeiranteDAO();

    public static void addFeirante(Feirante feirante) {
        try {
            // Adicionar validações de negócio aqui, se necessário
            feiranteDAO.insert(feirante);
        } catch (SQLException e) {
            throw new RuntimeException("Error adding feirante: " + e.getMessage(), e);
        }
    }

    public static void updateFeirante(Feirante feirante) {
        try {
            // Adicionar validações de negócio aqui, se necessário
            feiranteDAO.update(feirante);
        } catch (SQLException e) {
            throw new RuntimeException("Error updating feirante: " + e.getMessage(), e);
        }
    }

    public static void deleteFeirante(int id) { // Alterado de long cgm para int id
        try {
            feiranteDAO.delete(id); // Chamada atualizada
        }
        catch (SQLException e) {
            throw new RuntimeException("Error deleting feirante: " + e.getMessage(), e);
        }
    }

    public static Feirante getFeiranteById(int id) { // Renomeado de getFeiranteByCgm para getFeiranteById
        try {
            return feiranteDAO.getById(id); // Chamada atualizada
        }
        catch (SQLException e) {
            throw new RuntimeException("Error getting feirante by ID: " + e.getMessage(), e);
        }
    }

    public static Feirante getFeiranteByNome(String nome) {
        try {
            return feiranteDAO.getFeiranteByNome(nome);
        }
        catch (SQLException e) {
            throw new RuntimeException("Error getting feirante by name: " + e.getMessage(), e);
        }
    }

    public static List<Feirante> getAllFeirantes() {
        try {
            return feiranteDAO.getAll();
        }
        catch (SQLException e) {
            throw new RuntimeException("Error getting all feirantes: " + e.getMessage(), e);
        }
    }
}
