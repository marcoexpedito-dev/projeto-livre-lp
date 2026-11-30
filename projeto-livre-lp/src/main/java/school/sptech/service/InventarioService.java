package school.sptech.service;

import school.sptech.dao.InventarioDAO;
import school.sptech.dao.SobreviventeDAO;
import school.sptech.model.Inventario;
import school.sptech.model.Sobrevivente;

import java.sql.SQLException;

public class InventarioService {

    private final InventarioDAO inventarioDAO = new InventarioDAO();
    private final SobreviventeDAO sobreviventeDAO = new SobreviventeDAO();

    public Inventario consultar(int sobreviventeId) throws SQLException {
        Sobrevivente s = sobreviventeDAO.buscarPorId(sobreviventeId);
        if (s == null) {
            throw new IllegalArgumentException("Sobrevivente não encontrado.");
        }
        return inventarioDAO.buscarPorSobrevivente(s);
    }

    public void adicionarItem(int sobreviventeId, int itemId, int quantidade) throws SQLException {
        validarQuantidade(quantidade);
        if (sobreviventeDAO.buscarPorId(sobreviventeId) == null) {
            throw new IllegalArgumentException("Sobrevivente não encontrado.");
        }
        int estoque = inventarioDAO.consultarEstoque(itemId);
        if (estoque < 0) {
            throw new IllegalArgumentException("Item não encontrado.");
        }
        if (quantidade > estoque) {
            throw new IllegalArgumentException("Estoque insuficiente. Disponível: " + estoque);
        }
        inventarioDAO.adicionarItem(sobreviventeId, itemId, quantidade);
    }

    public void removerItem(int sobreviventeId, int itemId, int quantidade) throws SQLException {
        validarQuantidade(quantidade);
        if (sobreviventeDAO.buscarPorId(sobreviventeId) == null) {
            throw new IllegalArgumentException("Sobrevivente não encontrado.");
        }
        inventarioDAO.removerItem(sobreviventeId, itemId, quantidade);
    }

    public int consultarEstoque(int itemId) throws SQLException {
        return inventarioDAO.consultarEstoque(itemId);
    }

    private void validarQuantidade(int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
        }
    }
}
