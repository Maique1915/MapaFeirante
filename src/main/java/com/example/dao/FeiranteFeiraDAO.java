package com.example.dao;

import com.example.model.FeiranteFeira;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FeiranteFeiraDAO {

    private static final String JDBC_URL = "jdbc:sqlite:feirantes.db";

    public FeiranteFeiraDAO() {
    }

    private void createTable() {
        try (Connection conn = DriverManager.getConnection(JDBC_URL);
             Statement stmt = conn.createStatement()) {
            String sql = "CREATE TABLE IF NOT EXISTS feirante_feira (" +
                         "id INTEGER PRIMARY KEY," +
                         "feirante_id INTEGER," +
                         "feira_id INT," +
                         "numero_barraca VARCHAR(50)," +
                         "FOREIGN KEY (feirante_id) REFERENCES feirantes(id)," +
                         "FOREIGN KEY (feira_id) REFERENCES feiras(id)" +
                         ")";
            stmt.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void insertFeiranteFeira(FeiranteFeira feiranteFeira) {
        String sql = "INSERT INTO FeiranteFeira (feirante_id, idFeira) VALUES (?, ?)";
        try (Connection conn = DriverManager.getConnection(JDBC_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, feiranteFeira.getFeiranteId());
            pstmt.setInt(2, feiranteFeira.getIdFeira());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateFeiranteFeira(FeiranteFeira feiranteFeira) {
        String sql = "UPDATE FeiranteFeira SET feirante_id = ?, idFeira = ? WHERE idFeiranteFeira = ?";
        try (Connection conn = DriverManager.getConnection(JDBC_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, feiranteFeira.getFeiranteId());
            pstmt.setInt(2, feiranteFeira.getIdFeira());
            pstmt.setInt(3, feiranteFeira.getIdFeiranteFeira());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteFeiranteFeira(int id) {
        String sql = "DELETE FROM FeiranteFeira WHERE idFeiranteFeira = ?";
        try (Connection conn = DriverManager.getConnection(JDBC_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public FeiranteFeira getFeiranteFeiraById(int id) {
        String sql = "SELECT * FROM FeiranteFeira WHERE idFeiranteFeira = ?";
        try (Connection conn = DriverManager.getConnection(JDBC_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToFeiranteFeira(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<FeiranteFeira> getAllFeiranteFeiras() {
        List<FeiranteFeira> feiranteFeiras = new ArrayList<>();
        String sql = "SELECT * FROM FeiranteFeira";
        try (Connection conn = DriverManager.getConnection(JDBC_URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                feiranteFeiras.add(mapResultSetToFeiranteFeira(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return feiranteFeiras;
    }

    private FeiranteFeira mapResultSetToFeiranteFeira(ResultSet rs) throws SQLException {
        int idFeiranteFeira = rs.getInt("idFeiranteFeira");
        int feiranteId = rs.getInt("feirante_id");
        int idFeira = rs.getInt("idFeira");
        return new FeiranteFeira(idFeiranteFeira, feiranteId, idFeira);
    }
}
