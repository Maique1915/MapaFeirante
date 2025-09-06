package com.example.dao;

import com.example.model.Bancas;
import com.example.model.Feirante;
import com.example.model.FeiranteBanca;
import com.example.model.FeiranteBancaView;
import com.example.model.Feiras;
import com.example.model.Secoes;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class FeiranteBancaDAO extends BaseDAO<FeiranteBanca, Integer> {

    public FeiranteBancaDAO() {
        super();
    }

    public void createTable() throws SQLException {
        // This table should already be created by database.sql
    }

    @Override
    public void insert(FeiranteBanca feiranteBanca) throws SQLException {
        String sql = "INSERT INTO feirante_banca (feirante_id, banca_id) VALUES (?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, feiranteBanca.getFeiranteId());
            pstmt.setInt(2, feiranteBanca.getBancaId());
            pstmt.executeUpdate();
        }
    }

    public void delete(int feiranteId, int bancaId) throws SQLException {
        String sql = "DELETE FROM feirante_banca WHERE feirante_id = ? AND banca_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, feiranteId);
            pstmt.setInt(2, bancaId);
            pstmt.executeUpdate();
        }
    }

    public List<Bancas> getBancasByFeiranteId(int feiranteId) throws SQLException {
        List<Bancas> bancas = new ArrayList<>();
        String sql = "SELECT b.* FROM bancas b JOIN feirante_banca fb ON b.id = fb.banca_id WHERE fb.feirante_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, feiranteId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    bancas.add(new Bancas(rs.getInt("id"), rs.getInt("numero"), rs.getInt("secao_id"), rs.getInt("feira_id")));
                }
            }
        }
        return bancas;
    }

    public List<Feirante> getFeirantesByBancaId(int bancaId) throws SQLException {
        List<Feirante> feirantes = new ArrayList<>();
        String sql = "SELECT f.* FROM feirantes f JOIN feirante_banca fb ON f.id = fb.feirante_id WHERE fb.banca_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, bancaId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    feirantes.add(new Feirante(rs.getInt("id"), rs.getInt("cgm"), rs.getString("nome"), rs.getString("contato"), rs.getString("dono_numero")));
                }
            }
        }
        return feirantes;
    }

    public List<FeiranteBancaView> getAllForView() throws SQLException {
        List<FeiranteBancaView> feiranteBancas = new ArrayList<>();
        String sql = "SELECT f.id as feirante_id, f.nome as feirante_nome, f.cgm as feirante_cgm, " +
                     "b.id as banca_id, b.numero as banca_numero, b.secao_id as banca_secao_id, b.feira_id as banca_feira_id, " +
                     "fr.id as feira_id, fr.nome as feira_nome, " +
                     "s.id as secao_id, s.nome as secao_nome " +
                     "FROM feirante_banca fb " +
                     "JOIN feirantes f ON fb.feirante_id = f.id " +
                     "JOIN bancas b ON fb.banca_id = b.id " +
                     "JOIN feiras fr ON b.feira_id = fr.id " +
                     "JOIN secoes s ON b.secao_id = s.id";
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Feirante feirante = new Feirante(rs.getInt("feirante_id"), rs.getInt("feirante_cgm"), rs.getString("feirante_nome"), null, null);
                Bancas banca = new Bancas(rs.getInt("banca_id"), rs.getInt("banca_numero"), rs.getInt("banca_secao_id"), rs.getInt("banca_feira_id"));
                Feiras feira = new Feiras(rs.getInt("feira_id"), rs.getString("feira_nome"));
                Secoes secao = new Secoes(rs.getInt("secao_id"), rs.getString("secao_nome"));
                feiranteBancas.add(new FeiranteBancaView(feirante, banca, feira, secao));
            }
        }
        return feiranteBancas;
    }

    @Override
    protected FeiranteBanca mapResultSetToEntity(ResultSet rs) throws SQLException {
        // Not used in this simplified version
        return null;
    }
    
    @Override
    public void update(FeiranteBanca entity) throws SQLException {
        // Not applicable
    }

    @Override
    public void delete(Integer id) throws SQLException {
        // Not applicable
    }

    @Override
    public FeiranteBanca getById(Integer id) throws SQLException {
        // Not applicable
        return null;
    }
    
    @Override
    public List<FeiranteBanca> getAll() throws SQLException {
        // Not applicable
        return null;
    }
}