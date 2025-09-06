package com.example.service;

import com.example.dao.FeiranteBancaDAO;
import com.example.model.FeiranteBanca;
import com.example.model.FeiranteBancaView;

import java.sql.SQLException;
import java.util.List;

public class FeiranteBancaService {
    private static final FeiranteBancaDAO feiranteBancaDAO = new FeiranteBancaDAO();

    public static void addFeiranteToBanca(int feiranteId, int bancaId) {
        try {
            feiranteBancaDAO.insert(new FeiranteBanca(feiranteId, bancaId));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void removeFeiranteFromBanca(int feiranteId, int bancaId) {
        try {
            feiranteBancaDAO.delete(feiranteId, bancaId);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static List<FeiranteBancaView> getAllForView() {
        try {
            return feiranteBancaDAO.getAllForView();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static List<com.example.model.Bancas> getBancasByFeiranteId(int feiranteId) {
        try {
            return feiranteBancaDAO.getBancasByFeiranteId(feiranteId);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static List<com.example.model.Feirante> getFeirantesByBancaId(int bancaId) {
        try {
            return feiranteBancaDAO.getFeirantesByBancaId(bancaId);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}