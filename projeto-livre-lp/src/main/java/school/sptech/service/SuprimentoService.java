package school.sptech.service;

import school.sptech.dao.SuprimentoDAO;
import school.sptech.model.Suprimento;

import java.sql.SQLException;
import java.util.List;

public class SuprimentoService {

    private final SuprimentoDAO dao = new SuprimentoDAO();

    public void cadastrar(Suprimento s) throws SQLException {
        ItemValidador.validar(s);
        dao.inserir(s);
    }

    public List<Suprimento> listar() throws SQLException {
        return dao.listar();
    }

    public Suprimento buscarPorId(int id) throws SQLException {
        return dao.buscarPorId(id);
    }

    public boolean atualizar(Suprimento s) throws SQLException {
        ItemValidador.validar(s);
        return dao.atualizar(s);
    }

    public boolean remover(int id) throws SQLException {
        return dao.remover(id);
    }
}
