package com.example.service;

import com.example.dao.BancasDAO;
import com.example.model.Bancas;

import java.sql.SQLException;
import java.util.List;

public class BancasService {
    private static final BancasDAO bancasDAO = new BancasDAO();

    public static void addBancas(Bancas banca) {
        try {
            bancasDAO.insert(banca);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static List<Bancas> getAll() {
        try {
            return bancasDAO.getAll();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static Bancas getBancaById(int id) {
        try {
            return bancasDAO.getById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void updateBancas(Bancas banca) {
        try {
            bancasDAO.update(banca);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void deleteBancas(int id) {
        try {
            bancasDAO.delete(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}