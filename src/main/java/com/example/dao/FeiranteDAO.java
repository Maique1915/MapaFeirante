package com.example.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.example.model.Feirante;

public class FeiranteDAO extends BaseDAO<Feirante, Integer> { // Alterado de Long para Integer

    public FeiranteDAO() {
        super();
    }

    // @Override // createTable foi movido para DatabaseInitializer ou Main, mas se existir aqui, precisa ser atualizado
    public void createTable() {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            String sql = "CREATE TABLE IF NOT EXISTS feirantes (" +
                         "id INT AUTO_INCREMENT PRIMARY KEY," + // Alterado para id como PK
                         "cgm BIGINT UNIQUE NOT NULL," + // cgm agora é UNIQUE NOT NULL
                         "nome VARCHAR(255) NOT NULL," +
                         "contato VARCHAR(50)," +
                         "dono_numero VARCHAR(255)" +
                         ")";
            stmt.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void insert(Feirante feirante) throws SQLException {
        System.out.println("Entering insertFeirante method.");
        // SQL alterado para incluir 'id' e 'cgm' como colunas separadas
        String sql = "INSERT INTO feirantes (id, cgm, nome, contato, dono_numero) VALUES (?, ?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            conn = getConnection();
            conn.setAutoCommit(false); // Start transaction
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, feirante.getId()); // Novo: set id
            pstmt.setLong(2, feirante.getCgm()); // cgm agora é o segundo parâmetro
            pstmt.setString(3, feirante.getNome());
            pstmt.setString(4, feirante.getContato());
            pstmt.setString(5, feirante.getDonoNumero());
            int rowsAffected = pstmt.executeUpdate();
            System.out.println("Rows affected by insertFeirante: " + rowsAffected);
            conn.commit(); // Commit transaction
        } catch (SQLException e) {
            System.err.println("SQLException in insertFeirante: " + e.getMessage());
            e.printStackTrace();
            if (conn != null) {
                try {
                    System.err.println("Transaction is being rolled back.");
                    conn.rollback(); // Rollback transaction on error
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            throw e; // Re-throw exception for service layer to handle
        } finally {
            try {
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Exiting insertFeirante method.");
    }

    @Override
    public void update(Feirante feirante) throws SQLException {
        // Atualizado para usar 'id' na cláusula WHERE
        String sql = "UPDATE feirantes SET cgm = ?, nome = ?, contato = ?, dono_numero = ? WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setLong(1, feirante.getCgm()); // cgm agora é o primeiro parâmetro
            pstmt.setString(2, feirante.getNome());
            pstmt.setString(3, feirante.getContato());
            pstmt.setString(4, feirante.getDonoNumero());
            pstmt.setInt(5, feirante.getId()); // Novo: set id para WHERE
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            throw e; // Re-throw exception
        }
    }

    @Override
    public void delete(Integer id) throws SQLException { // Alterado de Long cgm para Integer id
        // Atualizado para usar 'id' na cláusula WHERE
        String sql = "DELETE FROM feirantes WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id); // Novo: set id
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            throw e; // Re-throw exception
        }
    }

    @Override
    public List<Feirante> getAll() throws SQLException {
        List<Feirante> feirantes = new ArrayList<>();
        String sql = "SELECT * FROM feirantes";
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                feirantes.add(mapResultSetToEntity(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw e; // Re-throw exception
        }
        return feirantes;
    }

    public Feirante getFeiranteByNome(String nome) throws SQLException {
        String sql = "SELECT * FROM feirantes WHERE nome = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, nome);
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
    public Feirante getById(Integer id) throws SQLException { // Alterado de Long cgm para Integer id
        System.out.println("Entering getFeiranteById method. Searching for ID: " + id);
        // Atualizado para usar 'id' na cláusula WHERE
        String sql = "SELECT * FROM feirantes WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id); // Novo: set id
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Feirante foundFeirante = mapResultSetToEntity(rs);
                    System.out.println("Feirante found: " + foundFeirante.getNome() + " (ID: " + foundFeirante.getId() + ")");
                    return foundFeirante;
                }
            }
        } catch (SQLException e) {
            System.err.println("SQLException in getFeiranteById: " + e.getMessage());
            e.printStackTrace();
            throw e; // Re-throw exception
        }
        System.out.println("Feirante with ID " + id + " not found.");
        return null;
    }

    @Override
    protected Feirante mapResultSetToEntity(ResultSet rs) throws SQLException {
        int id = rs.getInt("id"); // Novo: get id
        long cgm = rs.getLong("cgm");
        String nome = rs.getString("nome");
        String contato = rs.getString("contato");
        String donoNumero = rs.getString("dono_numero");
        // Construtor atualizado para incluir 'id'
        return new Feirante(id, cgm, nome, contato, donoNumero);
    }
}
