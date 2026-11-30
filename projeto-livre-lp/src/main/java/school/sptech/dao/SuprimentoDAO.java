package school.sptech.dao;

import school.sptech.database.ConexaoMySQL;
import school.sptech.model.Suprimento;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class SuprimentoDAO {

    private static final String SELECT_BASE =
            "SELECT i.id, i.nome, i.peso, i.quantidade, i.descricao, s.categoria, s.validade "
                    + "FROM item i JOIN suprimento s ON s.item_id = i.id ";

    public void inserir(Suprimento sup) throws SQLException {
        String sqlItem = "INSERT INTO item (nome, peso, quantidade, descricao) VALUES (?, ?, ?, ?)";
        String sqlSup = "INSERT INTO suprimento (item_id, categoria, validade) VALUES (?, ?, ?)";

        try (Connection conn = ConexaoMySQL.getConexao()) {
            conn.setAutoCommit(false);
            try (PreparedStatement psItem = conn.prepareStatement(sqlItem, Statement.RETURN_GENERATED_KEYS)) {
                psItem.setString(1, sup.getNome());
                psItem.setDouble(2, sup.getPeso());
                psItem.setInt(3, sup.getQuantidade());
                psItem.setString(4, sup.getDescricao());
                psItem.executeUpdate();

                try (ResultSet rs = psItem.getGeneratedKeys()) {
                    if (rs.next()) {
                        sup.setId(rs.getInt(1));
                    }
                }

                try (PreparedStatement psSup = conn.prepareStatement(sqlSup)) {
                    psSup.setInt(1, sup.getId());
                    psSup.setString(2, sup.getCategoria());
                    psSup.setString(3, sup.getValidade());
                    psSup.executeUpdate();
                }
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }

    public List<Suprimento> listar() throws SQLException {
        List<Suprimento> lista = new ArrayList<>();

        try (Connection conn = ConexaoMySQL.getConexao();
             PreparedStatement ps = conn.prepareStatement(SELECT_BASE + "ORDER BY i.id");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(montar(rs));
            }
        }
        return lista;
    }

    public Suprimento buscarPorId(int id) throws SQLException {
        try (Connection conn = ConexaoMySQL.getConexao();
             PreparedStatement ps = conn.prepareStatement(SELECT_BASE + "WHERE i.id = ?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return montar(rs);
                }
            }
        }
        return null;
    }

    public boolean atualizar(Suprimento sup) throws SQLException {
        String sql = "UPDATE item i JOIN suprimento s ON s.item_id = i.id "
                + "SET i.nome = ?, i.peso = ?, i.quantidade = ?, i.descricao = ?, "
                + "s.categoria = ?, s.validade = ? WHERE i.id = ?";

        try (Connection conn = ConexaoMySQL.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, sup.getNome());
            ps.setDouble(2, sup.getPeso());
            ps.setInt(3, sup.getQuantidade());
            ps.setString(4, sup.getDescricao());
            ps.setString(5, sup.getCategoria());
            ps.setString(6, sup.getValidade());
            ps.setInt(7, sup.getId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean remover(int id) throws SQLException {
        String sql = "DELETE i FROM item i JOIN suprimento s ON s.item_id = i.id WHERE i.id = ?";

        try (Connection conn = ConexaoMySQL.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    private Suprimento montar(ResultSet rs) throws SQLException {
        return new Suprimento(
                rs.getInt("id"),
                rs.getString("nome"),
                rs.getDouble("peso"),
                rs.getInt("quantidade"),
                rs.getString("descricao"),
                rs.getString("categoria"),
                rs.getString("validade"));
    }
}
