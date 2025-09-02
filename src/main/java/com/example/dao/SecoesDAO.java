package com.example.dao;

import com.example.model.Secoes;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SecoesDAO {

    private static final String JDBC_URL = "jdbc:sqlite:feirantes.db";

    public SecoesDAO() {
    }

    private void createTable() {
        try (Connection conn = DriverManager.getConnection(JDBC_URL);
             Statement stmt = conn.createStatement()) {
            String sql = "CREATE TABLE IF NOT EXISTS secoes (" +
                         "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                         "nome VARCHAR(100) UNIQUE" +
                         ")";
            stmt.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void insertSecoes(Secoes secao) {
        String sql = "INSERT INTO secoes (nome) VALUES (?)";
        try (Connection conn = DriverManager.getConnection(JDBC_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, secao.getNome());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateSecoes(Secoes secao) {
        String sql = "UPDATE secoes SET nome = ? WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(JDBC_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, secao.getNome());
            pstmt.setInt(2, secao.getId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteSecoes(int id) {
        String sql = "DELETE FROM secoes WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(JDBC_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Secoes getSecoesById(int id) {
        String sql = "SELECT * FROM secoes WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(JDBC_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToSecoes(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Secoes> getAllSecoes() {
        List<Secoes> secoes = new ArrayList<>();
        String sql = "SELECT * FROM secoes";
        try (Connection conn = DriverManager.getConnection(JDBC_URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                secoes.add(mapResultSetToSecoes(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return secoes;
    }

    private Secoes mapResultSetToSecoes(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String nome = rs.getString("nome");
        return new Secoes(id, nome);
    }
}
