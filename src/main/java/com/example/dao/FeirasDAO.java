package com.example.dao;

import com.example.model.Feiras;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FeirasDAO {

    private static final String JDBC_URL = "jdbc:sqlite:feirantes.db";

    public FeirasDAO() {
    }

    private void createTable() {
        try (Connection conn = DriverManager.getConnection(JDBC_URL);
             Statement stmt = conn.createStatement()) {
            String sql = "CREATE TABLE IF NOT EXISTS feiras (" +
                         "id INTEGER PRIMARY KEY," +
                         "nome VARCHAR(100) NOT NULL UNIQUE" +
                         ")";
            stmt.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void insertFeiras(Feiras feira) {
        String sql = "INSERT INTO Feiras (nome, local, data) VALUES (?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(JDBC_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, feira.getNome());
            pstmt.setString(2, feira.getLocal());
            pstmt.setString(3, feira.getData());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateFeiras(Feiras feira) {
        String sql = "UPDATE Feiras SET nome = ?, local = ?, data = ? WHERE idFeira = ?";
        try (Connection conn = DriverManager.getConnection(JDBC_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, feira.getNome());
            pstmt.setString(2, feira.getLocal());
            pstmt.setString(3, feira.getData());
            pstmt.setInt(4, feira.getId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteFeiras(int id) {
        String sql = "DELETE FROM Feiras WHERE idFeira = ?";
        try (Connection conn = DriverManager.getConnection(JDBC_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Feiras getFeirasById(int id) {
        String sql = "SELECT * FROM Feiras WHERE idFeira = ?";
        try (Connection conn = DriverManager.getConnection(JDBC_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToFeiras(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Feiras> getAllFeiras() {
        List<Feiras> feiras = new ArrayList<>();
        String sql = "SELECT * FROM Feiras";
        try (Connection conn = DriverManager.getConnection(JDBC_URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                feiras.add(mapResultSetToFeiras(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return feiras;
    }

    private Feiras mapResultSetToFeiras(ResultSet rs) throws SQLException {
        int id = rs.getInt("idFeira");
        String nome = rs.getString("nome");
        String local = rs.getString("local");
        String data = rs.getString("data");
        return new Feiras(id, nome, local, data);
    }
}
