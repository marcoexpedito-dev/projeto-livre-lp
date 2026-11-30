package school.sptech.dao;

import school.sptech.database.ConexaoMySQL;
import school.sptech.model.Equipamento;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class EquipamentoDAO {

    private static final String SELECT_BASE =
            "SELECT i.id, i.nome, i.peso, i.quantidade, i.descricao, e.categoria, e.estado_conservacao "
                    + "FROM item i JOIN equipamento e ON e.item_id = i.id ";

    public void inserir(Equipamento eq) throws SQLException {
        String sqlItem = "INSERT INTO item (nome, peso, quantidade, descricao) VALUES (?, ?, ?, ?)";
        String sqlEq = "INSERT INTO equipamento (item_id, categoria, estado_conservacao) VALUES (?, ?, ?)";

        try (Connection conn = ConexaoMySQL.getConexao()) {
            conn.setAutoCommit(false);
            try (PreparedStatement psItem = conn.prepareStatement(sqlItem, Statement.RETURN_GENERATED_KEYS)) {
                psItem.setString(1, eq.getNome());
                psItem.setDouble(2, eq.getPeso());
                psItem.setInt(3, eq.getQuantidade());
                psItem.setString(4, eq.getDescricao());
                psItem.executeUpdate();

                try (ResultSet rs = psItem.getGeneratedKeys()) {
                    if (rs.next()) {
                        eq.setId(rs.getInt(1));
                    }
                }

                try (PreparedStatement psEq = conn.prepareStatement(sqlEq)) {
                    psEq.setInt(1, eq.getId());
                    psEq.setString(2, eq.getCategoria());
                    psEq.setString(3, eq.getEstadoConservacao());
                    psEq.executeUpdate();
                }
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }

    public List<Equipamento> listar() throws SQLException {
        List<Equipamento> lista = new ArrayList<>();

        try (Connection conn = ConexaoMySQL.getConexao();
             PreparedStatement ps = conn.prepareStatement(SELECT_BASE + "ORDER BY i.id");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(montar(rs));
            }
        }
        return lista;
    }

    public Equipamento buscarPorId(int id) throws SQLException {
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

    public boolean atualizar(Equipamento eq) throws SQLException {
        String sql = "UPDATE item i JOIN equipamento e ON e.item_id = i.id "
                + "SET i.nome = ?, i.peso = ?, i.quantidade = ?, i.descricao = ?, "
                + "e.categoria = ?, e.estado_conservacao = ? WHERE i.id = ?";

        try (Connection conn = ConexaoMySQL.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, eq.getNome());
            ps.setDouble(2, eq.getPeso());
            ps.setInt(3, eq.getQuantidade());
            ps.setString(4, eq.getDescricao());
            ps.setString(5, eq.getCategoria());
            ps.setString(6, eq.getEstadoConservacao());
            ps.setInt(7, eq.getId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean remover(int id) throws SQLException {
        String sql = "DELETE i FROM item i JOIN equipamento e ON e.item_id = i.id WHERE i.id = ?";

        try (Connection conn = ConexaoMySQL.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    private Equipamento montar(ResultSet rs) throws SQLException {
        return new Equipamento(
                rs.getInt("id"),
                rs.getString("nome"),
                rs.getDouble("peso"),
                rs.getInt("quantidade"),
                rs.getString("descricao"),
                rs.getString("categoria"),
                rs.getString("estado_conservacao"));
    }
}
