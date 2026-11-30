package school.sptech.service;

import school.sptech.dao.ArmaDAO;
import school.sptech.model.Arma;

import java.sql.SQLException;
import java.util.List;

public class ArmaService {

    private final ArmaDAO dao = new ArmaDAO();

    public void cadastrar(Arma a) throws SQLException {
        validar(a);
        dao.inserir(a);
    }

    public List<Arma> listar() throws SQLException {
        return dao.listar();
    }

    public Arma buscarPorId(int id) throws SQLException {
        return dao.buscarPorId(id);
    }

    public boolean atualizar(Arma a) throws SQLException {
        validar(a);
        return dao.atualizar(a);
    }

    public boolean remover(int id) throws SQLException {
        return dao.remover(id);
    }

    private void validar(Arma a) {
        ItemValidador.validar(a);
        if (a.getDano() < 0) {
            throw new IllegalArgumentException("O dano não pode ser negativo.");
        }
        if (a.getDurabilidade() < 0 || a.getDurabilidade() > 100) {
            throw new IllegalArgumentException("A durabilidade deve estar entre 0 e 100.");
        }
    }
}
