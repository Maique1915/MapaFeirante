package com.example.dao;

import com.example.model.Feirante;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FeiranteDAO {

    private static final String JDBC_URL = "jdbc:sqlite:feirantes.db";

    public FeiranteDAO() {
    }

    private void createTable() {
        try (Connection conn = DriverManager.getConnection(JDBC_URL);
             Statement stmt = conn.createStatement()) {
            String sql = "CREATE TABLE IF NOT EXISTS feirantes (" +
                         "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                         "cgm INTEGER," +
                         "nome VARCHAR(255) NOT NULL," +
                         "email VARCHAR(255)," +
                         "telefone VARCHAR(50)," +
                         "dono_numero VARCHAR(255)" +
                         ")";
            stmt.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void insertFeirante(Feirante feirante) {
        String sql = "INSERT INTO Feirantes (nome, cgm, email, telefone, dono_numero) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(JDBC_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, feirante.getNome());
            pstmt.setString(2, feirante.getCgm());
            pstmt.setString(3, feirante.getEmail());
            pstmt.setString(4, feirante.getTelefone());
            pstmt.setString(5, feirante.getDonoNumero());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateFeirante(Feirante feirante) {
        String sql = "UPDATE Feirantes SET nome = ?, cgm = ?, email = ?, telefone = ?, dono_numero = ? WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(JDBC_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, feirante.getNome());
            pstmt.setString(2, feirante.getCgm());
            pstmt.setString(3, feirante.getEmail());
            pstmt.setString(4, feirante.getTelefone());
            pstmt.setString(5, feirante.getDonoNumero());
            pstmt.setInt(6, feirante.getId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteFeirante(int id) {
        String sql = "DELETE FROM Feirantes WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(JDBC_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Feirante getFeiranteById(int id) {
        String sql = "SELECT * FROM Feirantes WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(JDBC_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToFeirante(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Feirante> getAllFeirantes() {
        List<Feirante> feirantes = new ArrayList<>();
        String sql = "SELECT * FROM Feirantes";
        try (Connection conn = DriverManager.getConnection(JDBC_URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                feirantes.add(mapResultSetToFeirante(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return feirantes;
    }

    public Feirante getFeiranteByNome(String nome) {
        String sql = "SELECT * FROM Feirantes WHERE nome = ?";
        try (Connection conn = DriverManager.getConnection(JDBC_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, nome);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToFeirante(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public Feirante getFeiranteByCgm(String cgm) {
        String sql = "SELECT * FROM Feirantes WHERE cgm = ?";
        try (Connection conn = DriverManager.getConnection(JDBC_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, cgm);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToFeirante(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    private Feirante mapResultSetToFeirante(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String nome = rs.getString("nome");
        String cgm = rs.getString("cgm");
        String email = rs.getString("email");
        String telefone = rs.getString("telefone");
        String donoNumero = rs.getString("dono_numero");
        return new Feirante(id, cgm, nome, email, telefone, donoNumero);
    }
}
