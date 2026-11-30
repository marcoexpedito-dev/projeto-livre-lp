package school.sptech.dao;

import school.sptech.database.ConexaoMySQL;
import school.sptech.model.Inventario;
import school.sptech.model.Item;
import school.sptech.model.ItemInventario;
import school.sptech.model.Sobrevivente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class InventarioDAO {

    public Inventario buscarPorSobrevivente(Sobrevivente sobrevivente) throws SQLException {
        String sqlInv = "SELECT id FROM inventario WHERE sobrevivente_id = ?";
        String sqlItens = "SELECT i.id, i.nome, i.peso, i.quantidade AS estoque, i.descricao, ii.quantidade "
                + "FROM inventario_item ii JOIN item i ON i.id = ii.item_id "
                + "WHERE ii.inventario_id = ? ORDER BY i.id";

        try (Connection conn = ConexaoMySQL.getConexao();
             PreparedStatement psInv = conn.prepareStatement(sqlInv)) {
            psInv.setInt(1, sobrevivente.getId());

            try (ResultSet rsInv = psInv.executeQuery()) {
                if (!rsInv.next()) {
                    return null;
                }
                Inventario inventario = new Inventario(rsInv.getInt("id"), sobrevivente);

                try (PreparedStatement psItens = conn.prepareStatement(sqlItens)) {
                    psItens.setInt(1, inventario.getId());
                    try (ResultSet rs = psItens.executeQuery()) {
                        while (rs.next()) {
                            Item item = new Item(
                                    rs.getInt("id"),
                                    rs.getString("nome"),
                                    rs.getDouble("peso"),
                                    rs.getInt("estoque"),
                                    rs.getString("descricao"));
                            inventario.adicionarItem(new ItemInventario(item, rs.getInt("quantidade")));
                        }
                    }
                }
                return inventario;
            }
        }
    }


    public int consultarEstoque(int itemId) throws SQLException {
        String sql = "SELECT quantidade FROM item WHERE id = ?";

        try (Connection conn = ConexaoMySQL.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, itemId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("quantidade");
                }
            }
        }
        return -1;
    }


    public void adicionarItem(int sobreviventeId, int itemId, int quantidade) throws SQLException {
        String sqlInvId = "SELECT id FROM inventario WHERE sobrevivente_id = ?";
        String sqlEstoque = "UPDATE item SET quantidade = quantidade - ? WHERE id = ? AND quantidade >= ?";
        String sqlInv = "INSERT INTO inventario_item (inventario_id, item_id, quantidade) VALUES (?, ?, ?) "
                + "ON DUPLICATE KEY UPDATE quantidade = quantidade + ?";

        try (Connection conn = ConexaoMySQL.getConexao()) {
            conn.setAutoCommit(false);
            try {
                int inventarioId;
                try (PreparedStatement ps = conn.prepareStatement(sqlInvId)) {
                    ps.setInt(1, sobreviventeId);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            throw new SQLException("Sobrevivente sem inventário.");
                        }
                        inventarioId = rs.getInt("id");
                    }
                }

                try (PreparedStatement ps = conn.prepareStatement(sqlEstoque)) {
                    ps.setInt(1, quantidade);
                    ps.setInt(2, itemId);
                    ps.setInt(3, quantidade);
                    if (ps.executeUpdate() == 0) {
                        throw new SQLException("Estoque insuficiente ou item inexistente.");
                    }
                }

                try (PreparedStatement ps = conn.prepareStatement(sqlInv)) {
                    ps.setInt(1, inventarioId);
                    ps.setInt(2, itemId);
                    ps.setInt(3, quantidade);
                    ps.setInt(4, quantidade);
                    ps.executeUpdate();
                }
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }


    public void removerItem(int sobreviventeId, int itemId, int quantidade) throws SQLException {
        String sqlBusca = "SELECT ii.inventario_id, ii.quantidade FROM inventario_item ii "
                + "JOIN inventario inv ON inv.id = ii.inventario_id "
                + "WHERE inv.sobrevivente_id = ? AND ii.item_id = ?";
        String sqlAtualiza = "UPDATE inventario_item SET quantidade = quantidade - ? "
                + "WHERE inventario_id = ? AND item_id = ?";
        String sqlApaga = "DELETE FROM inventario_item WHERE inventario_id = ? AND item_id = ? AND quantidade = 0";
        String sqlEstoque = "UPDATE item SET quantidade = quantidade + ? WHERE id = ?";

        try (Connection conn = ConexaoMySQL.getConexao()) {
            conn.setAutoCommit(false);
            try {
                int inventarioId;
                int atual;

                try (PreparedStatement ps = conn.prepareStatement(sqlBusca)) {
                    ps.setInt(1, sobreviventeId);
                    ps.setInt(2, itemId);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            throw new SQLException("O sobrevivente não possui esse item.");
                        }
                        inventarioId = rs.getInt("inventario_id");
                        atual = rs.getInt("quantidade");
                    }
                }

                if (quantidade > atual) {
                    throw new SQLException("O sobrevivente só possui " + atual + " unidade(s) desse item.");
                }

                try (PreparedStatement ps = conn.prepareStatement(sqlAtualiza)) {
                    ps.setInt(1, quantidade);
                    ps.setInt(2, inventarioId);
                    ps.setInt(3, itemId);
                    ps.executeUpdate();
                }
                try (PreparedStatement ps = conn.prepareStatement(sqlApaga)) {
                    ps.setInt(1, inventarioId);
                    ps.setInt(2, itemId);
                    ps.executeUpdate();
                }
                try (PreparedStatement ps = conn.prepareStatement(sqlEstoque)) {
                    ps.setInt(1, quantidade);
                    ps.setInt(2, itemId);
                    ps.executeUpdate();
                }
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }
}
