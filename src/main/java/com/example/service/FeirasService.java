package com.example.service;

import java.sql.SQLException;
import java.util.List;

import com.example.dao.FeirasDAO;
import com.example.model.Feiras;

public class FeirasService {

    private static final FeirasDAO feirasDAO = new FeirasDAO();

    public static void addFeiras(Feiras feira) {
        try {
            // Adicionar validações de negócio aqui, se necessário
            feirasDAO.insert(feira);
        } catch (SQLException e) {
            throw new RuntimeException("Error adding fair: " + e.getMessage(), e);
        }
    }

    public static void updateFeiras(Feiras feira) {
        try {
            // Adicionar validações de negócio aqui, se necessário
            feirasDAO.update(feira);
        } catch (SQLException e) {
            throw new RuntimeException("Error updating fair: " + e.getMessage(), e);
        }
    }

    public static void deleteFeiras(int id) {
        try {
            feirasDAO.delete(id);
        } catch (SQLException e) {
            throw new RuntimeException("Error deleting fair: " + e.getMessage(), e);
        }
    }

    public static Feiras getFeirasById(int id) {
        try {
            return feirasDAO.getById(id);
        } catch (SQLException e) {
            throw new RuntimeException("Error getting fair by ID: " + e.getMessage(), e);
        }
    }

    public static List<Feiras> getAllFeiras() {
        try {
            return feirasDAO.getAll();
        } catch (SQLException e) {
            throw new RuntimeException("Error getting all fairs: " + e.getMessage(), e);
        }
    }
}
