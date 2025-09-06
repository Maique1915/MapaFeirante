package com.example.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.example.model.Feiras;

public class FeirasDAO extends BaseDAO<Feiras, Integer> {

    public FeirasDAO() {
        super();
    }

    public void createTable() throws SQLException {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            String sql = "CREATE TABLE IF NOT EXISTS feiras (" +
                         "id INT PRIMARY KEY AUTO_INCREMENT," +
                         "nome VARCHAR(100) NOT NULL UNIQUE" +
                         ")";
            stmt.execute(sql);
        }
    }

    @Override
    public void insert(Feiras feira) throws SQLException {
        
        String sql = "INSERT INTO feiras (nome) VALUES (?)";
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            conn = getConnection();
            conn.setAutoCommit(false); // Start transaction
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, feira.getNome());
            int rowsAffected = pstmt.executeUpdate();
            
            conn.commit(); // Commit transaction
        } catch (SQLException e) {
            
            e.printStackTrace();
            if (conn != null) {
                try {
                    System.err.println("Transaction is being rolled back.");
                    conn.rollback(); // Rollback transaction on error
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            throw e; // Re-throw exception
        } finally {
            try {
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Exiting insertFeiras method.");
    }

    @Override
    public void update(Feiras feira) throws SQLException {
        System.out.println("Entering updateFeiras method.");
        String sql = "UPDATE feiras SET nome = ? WHERE id = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            conn = getConnection();
            conn.setAutoCommit(false); // Start transaction
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, feira.getNome());
            pstmt.setInt(2, feira.getId());
            int rowsAffected = pstmt.executeUpdate();
            System.out.println("Rows affected by updateFeiras: " + rowsAffected);
            conn.commit(); // Commit transaction
        } catch (SQLException e) {
            System.err.println("SQLException in updateFeiras: " + e.getMessage());
            e.printStackTrace();
            if (conn != null) {
                try {
                    System.err.println("Transaction is being rolled back.");
                    conn.rollback(); // Rollback transaction on error
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            throw e; // Re-throw exception
        } finally {
            try {
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Exiting updateFeiras method.");
    }

    @Override
    public void delete(Integer id) throws SQLException {
        System.out.println("Entering deleteFeiras method.");
        String sql = "DELETE FROM feiras WHERE id = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            conn = getConnection();
            conn.setAutoCommit(false); // Start transaction
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            int rowsAffected = pstmt.executeUpdate();
            System.out.println("Rows affected by deleteFeiras: " + rowsAffected);
            conn.commit(); // Commit transaction
        } catch (SQLException e) {
            System.err.println("SQLException in deleteFeiras: " + e.getMessage());
            e.printStackTrace();
            if (conn != null) {
                try {
                    System.err.println("Transaction is being rolled back.");
                    conn.rollback(); // Rollback transaction on error
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            throw e; // Re-throw exception
        } finally {
            try {
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Exiting deleteFeiras method.");
    }

    @Override
    public Feiras getById(Integer id) throws SQLException {
        
        String sql = "SELECT * FROM feiras WHERE id = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                return mapResultSetToEntity(rs);
            }
        } catch (SQLException e) {
            System.err.println("SQLException in getFeirasById: " + e.getMessage());
            e.printStackTrace();
            throw e; // Re-throw exception
        } finally {
            try {
                if (rs != null) rs.close();
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Exiting getFeirasById method.");
        return null;
    }

    @Override
    public List<Feiras> getAll() throws SQLException {
        System.out.println("Entering getAllFeiras method.");
        List<Feiras> feiras = new ArrayList<>();
        String sql = "SELECT * FROM feiras";
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        try {
            conn = getConnection();
            stmt = conn.createStatement();
            rs = stmt.executeQuery(sql);
            while (rs.next()) {
                feiras.add(mapResultSetToEntity(rs));
            }
        } catch (SQLException e) {
            System.err.println("SQLException in getAllFeiras: " + e.getMessage());
            e.printStackTrace();
            throw e; // Re-throw exception
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Exiting getAllFeiras method.");
        return feiras;
    }

    @Override
    protected Feiras mapResultSetToEntity(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String nome = rs.getString("nome");
        return new Feiras(id, nome);
    }
}
