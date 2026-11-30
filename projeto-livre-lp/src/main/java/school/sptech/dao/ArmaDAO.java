package school.sptech.dao;

import school.sptech.database.ConexaoMySQL;
import school.sptech.model.Arma;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ArmaDAO {

    private static final String SELECT_BASE =
            "SELECT i.id, i.nome, i.peso, i.quantidade, i.descricao, a.tipo, a.dano, a.durabilidade "
                    + "FROM item i JOIN arma a ON a.item_id = i.id ";

    public void inserir(Arma arma) throws SQLException {
        String sqlItem = "INSERT INTO item (nome, peso, quantidade, descricao) VALUES (?, ?, ?, ?)";
        String sqlArma = "INSERT INTO arma (item_id, tipo, dano, durabilidade) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConexaoMySQL.getConexao()) {
            conn.setAutoCommit(false);
            try (PreparedStatement psItem = conn.prepareStatement(sqlItem, Statement.RETURN_GENERATED_KEYS)) {
                psItem.setString(1, arma.getNome());
                psItem.setDouble(2, arma.getPeso());
                psItem.setInt(3, arma.getQuantidade());
                psItem.setString(4, arma.getDescricao());
                psItem.executeUpdate();

                try (ResultSet rs = psItem.getGeneratedKeys()) {
                    if (rs.next()) {
                        arma.setId(rs.getInt(1));
                    }
                }

                try (PreparedStatement psArma = conn.prepareStatement(sqlArma)) {
                    psArma.setInt(1, arma.getId());
                    psArma.setString(2, arma.getTipo());
                    psArma.setInt(3, arma.getDano());
                    psArma.setInt(4, arma.getDurabilidade());
                    psArma.executeUpdate();
                }
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }

    public List<Arma> listar() throws SQLException {
        List<Arma> lista = new ArrayList<>();

        try (Connection conn = ConexaoMySQL.getConexao();
             PreparedStatement ps = conn.prepareStatement(SELECT_BASE + "ORDER BY i.id");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(montar(rs));
            }
        }
        return lista;
    }

    public Arma buscarPorId(int id) throws SQLException {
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

    public boolean atualizar(Arma arma) throws SQLException {

        String sql = "UPDATE item i JOIN arma a ON a.item_id = i.id "
                + "SET i.nome = ?, i.peso = ?, i.quantidade = ?, i.descricao = ?, "
                + "a.tipo = ?, a.dano = ?, a.durabilidade = ? WHERE i.id = ?";

        try (Connection conn = ConexaoMySQL.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, arma.getNome());
            ps.setDouble(2, arma.getPeso());
            ps.setInt(3, arma.getQuantidade());
            ps.setString(4, arma.getDescricao());
            ps.setString(5, arma.getTipo());
            ps.setInt(6, arma.getDano());
            ps.setInt(7, arma.getDurabilidade());
            ps.setInt(8, arma.getId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean remover(int id) throws SQLException {

        String sql = "DELETE i FROM item i JOIN arma a ON a.item_id = i.id WHERE i.id = ?";

        try (Connection conn = ConexaoMySQL.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    private Arma montar(ResultSet rs) throws SQLException {
        return new Arma(
                rs.getInt("id"),
                rs.getString("nome"),
                rs.getDouble("peso"),
                rs.getInt("quantidade"),
                rs.getString("descricao"),
                rs.getString("tipo"),
                rs.getInt("dano"),
                rs.getInt("durabilidade"));
    }
}
