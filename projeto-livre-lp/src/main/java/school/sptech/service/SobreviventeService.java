package school.sptech.service;

import school.sptech.dao.SobreviventeDAO;
import school.sptech.model.Sobrevivente;

import java.sql.SQLException;
import java.util.List;

public class SobreviventeService {

    private final SobreviventeDAO dao = new SobreviventeDAO();

    public void cadastrar(Sobrevivente s) throws SQLException {
        validar(s);
        dao.inserir(s);
    }

    public List<Sobrevivente> listar() throws SQLException {
        return dao.listar();
    }

    public Sobrevivente buscarPorId(int id) throws SQLException {
        return dao.buscarPorId(id);
    }

    public boolean atualizar(Sobrevivente s) throws SQLException {
        validar(s);
        return dao.atualizar(s);
    }

    public boolean remover(int id) throws SQLException {
        return dao.remover(id);
    }

    private void validar(Sobrevivente s) {
        if (s.getNome() == null || s.getNome().isBlank()) {
            throw new IllegalArgumentException("O nome é obrigatório.");
        }
        if (s.getIdade() <= 0) {
            throw new IllegalArgumentException("A idade deve ser maior que zero.");
        }
        if (s.getNivelExperiencia() < 1) {
            throw new IllegalArgumentException("O nível de experiência deve ser pelo menos 1.");
        }
    }
}
