package school.sptech.main;

import school.sptech.database.ConexaoMySQL;

import java.sql.Connection;
import java.sql.SQLException;

public class TesteConexao {

    public static void main(String[] args) {
        try (Connection conn = ConexaoMySQL.getConexao()) {
            System.out.println("Conectado ao banco: " + conn.getCatalog());
        } catch (SQLException e) {
            System.out.println("Erro ao conectar: " + e.getMessage());
        }
    }
}
