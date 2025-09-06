package com.example.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.example.model.Secoes;

public class SecoesDAO extends BaseDAO<Secoes, Integer> {

    public SecoesDAO() {
        super();
    }

    public void createTable() throws SQLException {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            String sql = "CREATE TABLE IF NOT EXISTS secoes (" +
                         "id INT PRIMARY KEY AUTO_INCREMENT," +
                         "nome VARCHAR(100) NOT NULL UNIQUE" +
                         ")";
            stmt.execute(sql);
        }
    }

    @Override
    public void insert(Secoes secao) throws SQLException {
        
        String sql = "INSERT INTO secoes (nome) VALUES (?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, secao.getNome());
            int rowsAffected = pstmt.executeUpdate();
            
        } catch (SQLException e) {
            
            e.printStackTrace();
            throw e; // Re-throw exception
        }
        
    }

    @Override
    public void update(Secoes secao) throws SQLException {
        String sql = "UPDATE secoes SET nome = ? WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, secao.getNome());
            pstmt.setInt(2, secao.getId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            throw e; // Re-throw exception
        }
    }

    @Override
    public void delete(Integer id) throws SQLException {
        String sql = "DELETE FROM secoes WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            throw e; // Re-throw exception
        }
    }

    @Override
    public Secoes getById(Integer id) throws SQLException {
        String sql = "SELECT * FROM secoes WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToEntity(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw e; // Re-throw exception
        }
        return null;
    }

    @Override
    public List<Secoes> getAll() throws SQLException {
        List<Secoes> secoes = new ArrayList<>();
        String sql = "SELECT * FROM secoes";
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                secoes.add(mapResultSetToEntity(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw e; // Re-throw exception
        }
        return secoes;
    }

    @Override
    protected Secoes mapResultSetToEntity(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String nome = rs.getString("nome");
        return new Secoes(id, nome);
    }
}