package school.sptech.dao;

import school.sptech.database.ConexaoMySQL;
import school.sptech.model.Sobrevivente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class SobreviventeDAO {

    public void inserir(Sobrevivente s) throws SQLException {
        String sql = "INSERT INTO sobrevivente (nome, idade, profissao, nivel_experiencia, localizacao, status) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        String sqlInv = "INSERT INTO inventario (sobrevivente_id) VALUES (?)";

        try (Connection conn = ConexaoMySQL.getConexao()) {
            conn.setAutoCommit(false);
            try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, s.getNome());
                ps.setInt(2, s.getIdade());
                ps.setString(3, s.getProfissao());
                ps.setInt(4, s.getNivelExperiencia());
                ps.setString(5, s.getLocalizacao());
                ps.setString(6, s.getStatus());
                ps.executeUpdate();

                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        s.setId(rs.getInt(1));
                    }
                }

                try (PreparedStatement psInv = conn.prepareStatement(sqlInv)) {
                    psInv.setInt(1, s.getId());
                    psInv.executeUpdate();
                }
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }

    public List<Sobrevivente> listar() throws SQLException {
        String sql = "SELECT * FROM sobrevivente ORDER BY id";
        List<Sobrevivente> lista = new ArrayList<>();

        try (Connection conn = ConexaoMySQL.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(montar(rs));
            }
        }
        return lista;
    }

    public Sobrevivente buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM sobrevivente WHERE id = ?";

        try (Connection conn = ConexaoMySQL.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return montar(rs);
                }
            }
        }
        return null;
    }

    public boolean atualizar(Sobrevivente s) throws SQLException {
        String sql = "UPDATE sobrevivente SET nome = ?, idade = ?, profissao = ?, "
                + "nivel_experiencia = ?, localizacao = ?, status = ? WHERE id = ?";

        try (Connection conn = ConexaoMySQL.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, s.getNome());
            ps.setInt(2, s.getIdade());
            ps.setString(3, s.getProfissao());
            ps.setInt(4, s.getNivelExperiencia());
            ps.setString(5, s.getLocalizacao());
            ps.setString(6, s.getStatus());
            ps.setInt(7, s.getId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean remover(int id) throws SQLException {
        String sql = "DELETE FROM sobrevivente WHERE id = ?";

        try (Connection conn = ConexaoMySQL.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    private Sobrevivente montar(ResultSet rs) throws SQLException {
        return new Sobrevivente(
                rs.getInt("id"),
                rs.getString("nome"),
                rs.getInt("idade"),
                rs.getString("profissao"),
                rs.getInt("nivel_experiencia"),
                rs.getString("localizacao"),
                rs.getString("status"));
    }
}
