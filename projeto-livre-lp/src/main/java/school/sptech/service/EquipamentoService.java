package school.sptech.service;

import school.sptech.dao.EquipamentoDAO;
import school.sptech.model.Equipamento;

import java.sql.SQLException;
import java.util.List;

public class EquipamentoService {

    private final EquipamentoDAO dao = new EquipamentoDAO();

    public void cadastrar(Equipamento e) throws SQLException {
        ItemValidador.validar(e);
        dao.inserir(e);
    }

    public List<Equipamento> listar() throws SQLException {
        return dao.listar();
    }

    public Equipamento buscarPorId(int id) throws SQLException {
        return dao.buscarPorId(id);
    }

    public boolean atualizar(Equipamento e) throws SQLException {
        ItemValidador.validar(e);
        return dao.atualizar(e);
    }

    public boolean remover(int id) throws SQLException {
        return dao.remover(id);
    }
}
