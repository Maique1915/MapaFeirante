package com.example.dao;

import com.example.model.Bancas;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BancasDAO {

    private static final String JDBC_URL = "jdbc:sqlite:feirantes.db";

    public BancasDAO() {
    }

    private void createTable() {
        try (Connection conn = DriverManager.getConnection(JDBC_URL);
             Statement stmt = conn.createStatement()) {
            String sql = "CREATE TABLE IF NOT EXISTS bancas (" +
                         "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                         "numero INT," +
                         "feirante_id INTEGER," +
                         "secao_id INT," +
                         "feira_id INT," +
                         "FOREIGN KEY (feirante_id) REFERENCES feirantes(id)," +
                         "FOREIGN KEY (secao_id) REFERENCES secoes(id)," +
                         "FOREIGN KEY (feira_id) REFERENCES feiras(id)" +
                         ")";
            stmt.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void insertBancas(Bancas banca) {
        String sql = "INSERT INTO bancas (numero, feirante_id, secao_id, feira_id) VALUES (?, ?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(JDBC_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, banca.getNumero());
            pstmt.setInt(2, banca.getFeiranteId());
            pstmt.setInt(3, banca.getSecao_id());
            pstmt.setInt(4, banca.getFeira_id());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateBancas(Bancas banca) {
        String sql = "UPDATE bancas SET numero = ?, feirante_id = ?, secao_id = ?, feira_id = ? WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(JDBC_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, banca.getNumero());
            pstmt.setInt(2, banca.getFeiranteId());
            pstmt.setInt(3, banca.getSecao_id());
            pstmt.setInt(4, banca.getFeira_id());
            pstmt.setInt(5, banca.getId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteBancas(int id) {
        String sql = "DELETE FROM bancas WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(JDBC_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Bancas getBancasById(int id) {
        String sql = "SELECT * FROM bancas WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(JDBC_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToBancas(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Bancas> getAllBancas() {
        List<Bancas> bancas = new ArrayList<>();
        String sql = "SELECT * FROM bancas";
        try (Connection conn = DriverManager.getConnection(JDBC_URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                bancas.add(mapResultSetToBancas(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return bancas;
    }

    private Bancas mapResultSetToBancas(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        int numero = rs.getInt("numero");
        int feiranteId = rs.getInt("feirante_id");
        int secao_id = rs.getInt("secao_id");
        int feira_id = rs.getInt("feira_id");
        return new Bancas(id, numero, feiranteId, secao_id, feira_id);
    }
}
