package com.example.dao;

import com.example.model.FeiranteProduto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FeiranteProdutoDAO {

    private static final String JDBC_URL = "jdbc:sqlite:feirantes.db";

    public FeiranteProdutoDAO() {
        createTable();
    }

    private void createTable() {
        try (Connection conn = DriverManager.getConnection(JDBC_URL);
             Statement stmt = conn.createStatement()) {
            String sql = "CREATE TABLE IF NOT EXISTS feirante_produto (" +
                         "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                         "feirante_id INTEGER," +
                         "produto_id INT," +
                         "FOREIGN KEY (feirante_id) REFERENCES feirantes(id)," +
                         "FOREIGN KEY (produto_id) REFERENCES produtos(id)" +
                         ")";
            stmt.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void insertFeiranteProduto(FeiranteProduto feiranteProduto) {
        String sql = "INSERT INTO feirante_produto (feirante_id, produto_id) VALUES (?, ?)";
        try (Connection conn = DriverManager.getConnection(JDBC_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, feiranteProduto.getFeiranteId());
            pstmt.setInt(2, feiranteProduto.getProduto_id());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateFeiranteProduto(FeiranteProduto feiranteProduto) {
        String sql = "UPDATE feirante_produto SET feirante_id = ?, produto_id = ? WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(JDBC_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, feiranteProduto.getFeiranteId());
            pstmt.setInt(2, feiranteProduto.getProduto_id());
            pstmt.setInt(3, feiranteProduto.getId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteFeiranteProduto(int id) {
        String sql = "DELETE FROM feirante_produto WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(JDBC_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public FeiranteProduto getFeiranteProdutoById(int id) {
        String sql = "SELECT * FROM feirante_produto WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(JDBC_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToFeiranteProduto(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<FeiranteProduto> getAllFeiranteProdutos() {
        List<FeiranteProduto> feiranteProdutos = new ArrayList<>();
        String sql = "SELECT * FROM feirante_produto";
        try (Connection conn = DriverManager.getConnection(JDBC_URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                feiranteProdutos.add(mapResultSetToFeiranteProduto(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return feiranteProdutos;
    }

    private FeiranteProduto mapResultSetToFeiranteProduto(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        int feiranteId = rs.getInt("feirante_id");
        int produto_id = rs.getInt("produto_id");
        return new FeiranteProduto(id, feiranteId, produto_id);
    }
}
