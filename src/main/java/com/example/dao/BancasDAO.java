package com.example.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.example.model.Bancas;

public class BancasDAO extends BaseDAO<Bancas, Integer> {

    public BancasDAO() {
        super();
    }

    public void createTable() throws SQLException {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            String sql = "CREATE TABLE IF NOT EXISTS bancas (" +
                         "id INT PRIMARY KEY AUTO_INCREMENT," +
                         "numero INT," +
                         "secao_id INT," +
                         "feira_id INT," +
                         "FOREIGN KEY (secao_id) REFERENCES secoes(id)," +
                         "FOREIGN KEY (feira_id) REFERENCES feiras(id)" +
                         ")";
            stmt.execute(sql);
        }
    }

    @Override
    public void insert(Bancas banca) throws SQLException {
        String sql = "INSERT INTO bancas (numero, secao_id, feira_id) VALUES (?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setInt(1, banca.getNumero());
            pstmt.setInt(2, banca.getSecao_id());
            pstmt.setInt(3, banca.getFeira_id());
            pstmt.executeUpdate();

            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    banca.setId(generatedKeys.getInt(1));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw e; // Re-throw exception
        }
    }

    public void addFeiranteToBanca(int feiranteId, int bancaId) throws SQLException {
        String sql = "INSERT INTO feirante_banca (feirante_id, banca_id) VALUES (?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, feiranteId);
            pstmt.setInt(2, bancaId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        }
    }


    @Override
    public void update(Bancas banca) throws SQLException {
        String sql = "UPDATE bancas SET numero = ?, secao_id = ?, feira_id = ? WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, banca.getNumero());
            pstmt.setInt(2, banca.getSecao_id());
            pstmt.setInt(3, banca.getFeira_id());
            pstmt.setInt(4, banca.getId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            throw e; // Re-throw exception
        }
    }

    @Override
    public void delete(Integer id) throws SQLException {
        String sql = "DELETE FROM bancas WHERE id = ?";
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
    public Bancas getById(Integer id) throws SQLException {
        String sql = "SELECT b.*, f.nome as feira_nome, s.nome as secao_nome FROM bancas b " +
                     "JOIN feiras f ON b.feira_id = f.id " +
                     "JOIN secoes s ON b.secao_id = s.id " +
                     "WHERE b.id = ?";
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
    public List<Bancas> getAll() throws SQLException {
        List<Bancas> bancas = new ArrayList<>();
        String sql = "SELECT b.*, f.nome as feira_nome, s.nome as secao_nome FROM bancas b " +
                     "JOIN feiras f ON b.feira_id = f.id " +
                     "JOIN secoes s ON b.secao_id = s.id";
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                bancas.add(mapResultSetToEntity(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw e; // Re-throw exception
        }
        return bancas;
    }

    @Override
    protected Bancas mapResultSetToEntity(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        int numero = rs.getInt("numero");
        int secao_id = rs.getInt("secao_id");
        int feira_id = rs.getInt("feira_id");
        String feiraNome = rs.getString("feira_nome");
        String secaoNome = rs.getString("secao_nome");
        return new Bancas(id, numero, secao_id, feira_id, feiraNome, secaoNome);
    }
}
