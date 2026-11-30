package school.sptech.main;

import school.sptech.database.ConexaoMySQL;
import school.sptech.model.Arma;
import school.sptech.model.Equipamento;
import school.sptech.model.Inventario;
import school.sptech.model.ItemInventario;
import school.sptech.model.Sobrevivente;
import school.sptech.model.Suprimento;
import school.sptech.service.ArmaService;
import school.sptech.service.EquipamentoService;
import school.sptech.service.InventarioService;
import school.sptech.service.SobreviventeService;
import school.sptech.service.SuprimentoService;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class Main {

    private static final SobreviventeService sobreviventeService = new SobreviventeService();
    private static final ArmaService armaService = new ArmaService();
    private static final SuprimentoService suprimentoService = new SuprimentoService();
    private static final EquipamentoService equipamentoService = new EquipamentoService();
    private static final InventarioService inventarioService = new InventarioService();

    static void main() {
        try (Connection conn = ConexaoMySQL.getConexao()) {
            System.out.println("Conectado ao banco: " + conn.getCatalog());
        } catch (SQLException e) {
            System.out.println("Não foi possível conectar ao banco: " + e.getMessage());
            return;
        }

        int opcao;
        do {
            System.out.println("\n===== ÚLTIMO DIA - Preparação para o Apocalipse Zumbi =====");
            System.out.println("1 - Sobreviventes");
            System.out.println("2 - Armas");
            System.out.println("3 - Suprimentos");
            System.out.println("4 - Equipamentos");
            System.out.println("5 - Inventário");
            System.out.println("0 - Sair");
            opcao = Console.lerInt("Opção: ");

            switch (opcao) {
                case 1 -> menuSobreviventes();
                case 2 -> menuArmas();
                case 3 -> menuSuprimentos();
                case 4 -> menuEquipamentos();
                case 5 -> menuInventario();
                case 0 -> System.out.println("Boa sorte lá fora, sobrevivente!");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }


    private static void menuSobreviventes() {
        int opcao;
        do {
            System.out.println("\n--- SOBREVIVENTES ---");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar");
            System.out.println("3 - Consultar por ID");
            System.out.println("4 - Atualizar");
            System.out.println("5 - Remover");
            System.out.println("0 - Voltar");
            opcao = Console.lerInt("Opção: ");

            try {
                switch (opcao) {
                    case 1 -> cadastrarSobrevivente();
                    case 2 -> listarSobreviventes();
                    case 3 -> consultarSobrevivente();
                    case 4 -> atualizarSobrevivente();
                    case 5 -> removerSobrevivente();
                    case 0 -> { }
                    default -> System.out.println("Opção inválida.");
                }
            } catch (SQLException e) {
                System.out.println("Erro no banco de dados: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Atenção: " + e.getMessage());
            }
        } while (opcao != 0);
    }

    private static void cadastrarSobrevivente() throws SQLException {
        String nome = Console.lerTexto("Nome: ");
        int idade = Console.lerInt("Idade: ");
        String profissao = Console.lerTexto("Profissão: ");
        int nivel = Console.lerInt("Nível de experiência (1 ou mais): ");
        String local = Console.lerTexto("Localização: ");
        String status = Console.lerTexto("Status (ex: Vivo, Ferido): ");

        Sobrevivente s = new Sobrevivente(nome, idade, profissao, nivel, local, status);
        sobreviventeService.cadastrar(s);
        System.out.println("Sobrevivente cadastrado com ID " + s.getId() + " (inventário criado).");
    }

    private static void listarSobreviventes() throws SQLException {
        List<Sobrevivente> lista = sobreviventeService.listar();
        if (lista.isEmpty()) {
            System.out.println("Nenhum sobrevivente cadastrado.");
        }
        for (Sobrevivente s : lista) {
            System.out.println(s);
        }
    }

    private static void consultarSobrevivente() throws SQLException {
        int id = Console.lerInt("ID do sobrevivente: ");
        Sobrevivente s = sobreviventeService.buscarPorId(id);
        System.out.println(s != null ? s : "Sobrevivente não encontrado.");
    }

    private static void atualizarSobrevivente() throws SQLException {
        int id = Console.lerInt("ID do sobrevivente: ");
        Sobrevivente s = sobreviventeService.buscarPorId(id);
        if (s == null) {
            System.out.println("Sobrevivente não encontrado.");
            return;
        }
        System.out.println("(Aperte Enter para manter o valor atual)");
        s.setNome(Console.lerTexto("Nome", s.getNome()));
        s.setIdade(Console.lerInt("Idade", s.getIdade()));
        s.setProfissao(Console.lerTexto("Profissão", s.getProfissao()));
        s.setNivelExperiencia(Console.lerInt("Nível de experiência", s.getNivelExperiencia()));
        s.setLocalizacao(Console.lerTexto("Localização", s.getLocalizacao()));
        s.setStatus(Console.lerTexto("Status", s.getStatus()));

        sobreviventeService.atualizar(s);
        System.out.println("Sobrevivente atualizado.");
    }

    private static void removerSobrevivente() throws SQLException {
        int id = Console.lerInt("ID do sobrevivente: ");
        System.out.println(sobreviventeService.remover(id)
                ? "Sobrevivente removido (o inventário dele também)."
                : "Sobrevivente não encontrado.");
    }

    private static void menuArmas() {
        int opcao;
        do {
            System.out.println("\n--- ARMAS ---");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar");
            System.out.println("3 - Consultar por ID");
            System.out.println("4 - Atualizar");
            System.out.println("5 - Remover");
            System.out.println("0 - Voltar");
            opcao = Console.lerInt("Opção: ");

            try {
                switch (opcao) {
                    case 1 -> cadastrarArma();
                    case 2 -> listarArmas();
                    case 3 -> consultarArma();
                    case 4 -> atualizarArma();
                    case 5 -> removerArma();
                    case 0 -> { }
                    default -> System.out.println("Opção inválida.");
                }
            } catch (SQLException e) {
                System.out.println("Erro no banco de dados: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Atenção: " + e.getMessage());
            }
        } while (opcao != 0);
    }

    private static void cadastrarArma() throws SQLException {
        String nome = Console.lerTexto("Nome: ");
        double peso = Console.lerDouble("Peso (kg): ");
        int quantidade = Console.lerInt("Quantidade em estoque: ");
        String descricao = Console.lerTexto("Descrição: ");
        String tipo = Console.lerTexto("Tipo (ex: Corpo a corpo, Arma de fogo): ");
        int dano = Console.lerInt("Dano: ");
        int durabilidade = Console.lerInt("Durabilidade (0 a 100): ");

        Arma a = new Arma(nome, peso, quantidade, descricao, tipo, dano, durabilidade);
        armaService.cadastrar(a);
        System.out.println("Arma cadastrada com ID " + a.getId() + ".");
    }

    private static void listarArmas() throws SQLException {
        List<Arma> lista = armaService.listar();
        if (lista.isEmpty()) {
            System.out.println("Nenhuma arma cadastrada.");
        }
        for (Arma a : lista) {
            System.out.println(a);
        }
    }

    private static void consultarArma() throws SQLException {
        int id = Console.lerInt("ID da arma: ");
        Arma a = armaService.buscarPorId(id);
        System.out.println(a != null ? a : "Arma não encontrada.");
    }

    private static void atualizarArma() throws SQLException {
        int id = Console.lerInt("ID da arma: ");
        Arma a = armaService.buscarPorId(id);
        if (a == null) {
            System.out.println("Arma não encontrada.");
            return;
        }
        System.out.println("(Aperte Enter para manter o valor atual)");
        a.setNome(Console.lerTexto("Nome", a.getNome()));
        a.setPeso(Console.lerDouble("Peso", a.getPeso()));
        a.setQuantidade(Console.lerInt("Quantidade em estoque", a.getQuantidade()));
        a.setDescricao(Console.lerTexto("Descrição", a.getDescricao()));
        a.setTipo(Console.lerTexto("Tipo", a.getTipo()));
        a.setDano(Console.lerInt("Dano", a.getDano()));
        a.setDurabilidade(Console.lerInt("Durabilidade", a.getDurabilidade()));

        armaService.atualizar(a);
        System.out.println("Arma atualizada.");
    }

    private static void removerArma() throws SQLException {
        int id = Console.lerInt("ID da arma: ");
        System.out.println(armaService.remover(id) ? "Arma removida." : "Arma não encontrada.");
    }


    private static void menuSuprimentos() {
        int opcao;
        do {
            System.out.println("\n--- SUPRIMENTOS ---");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar");
            System.out.println("3 - Atualizar");
            System.out.println("4 - Remover");
            System.out.println("0 - Voltar");
            opcao = Console.lerInt("Opção: ");

            try {
                switch (opcao) {
                    case 1 -> cadastrarSuprimento();
                    case 2 -> listarSuprimentos();
                    case 3 -> atualizarSuprimento();
                    case 4 -> removerSuprimento();
                    case 0 -> { }
                    default -> System.out.println("Opção inválida.");
                }
            } catch (SQLException e) {
                System.out.println("Erro no banco de dados: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Atenção: " + e.getMessage());
            }
        } while (opcao != 0);
    }

    private static void cadastrarSuprimento() throws SQLException {
        String nome = Console.lerTexto("Nome: ");
        double peso = Console.lerDouble("Peso (kg): ");
        int quantidade = Console.lerInt("Quantidade em estoque: ");
        String descricao = Console.lerTexto("Descrição: ");
        String categoria = Console.lerTexto("Categoria (ex: Água, Alimento, Medicamento): ");
        String validade = Console.lerTexto("Validade (AAAA-MM-DD): ");

        Suprimento s = new Suprimento(nome, peso, quantidade, descricao, categoria, validade);
        suprimentoService.cadastrar(s);
        System.out.println("Suprimento cadastrado com ID " + s.getId() + ".");
    }

    private static void listarSuprimentos() throws SQLException {
        List<Suprimento> lista = suprimentoService.listar();
        if (lista.isEmpty()) {
            System.out.println("Nenhum suprimento cadastrado.");
        }
        for (Suprimento s : lista) {
            System.out.println(s);
        }
    }

    private static void atualizarSuprimento() throws SQLException {
        int id = Console.lerInt("ID do suprimento: ");
        Suprimento s = suprimentoService.buscarPorId(id);
        if (s == null) {
            System.out.println("Suprimento não encontrado.");
            return;
        }
        System.out.println("(Aperte Enter para manter o valor atual)");
        s.setNome(Console.lerTexto("Nome", s.getNome()));
        s.setPeso(Console.lerDouble("Peso", s.getPeso()));
        s.setQuantidade(Console.lerInt("Quantidade em estoque", s.getQuantidade()));
        s.setDescricao(Console.lerTexto("Descrição", s.getDescricao()));
        s.setCategoria(Console.lerTexto("Categoria", s.getCategoria()));
        s.setValidade(Console.lerTexto("Validade", s.getValidade()));

        suprimentoService.atualizar(s);
        System.out.println("Suprimento atualizado.");
    }

    private static void removerSuprimento() throws SQLException {
        int id = Console.lerInt("ID do suprimento: ");
        System.out.println(suprimentoService.remover(id)
                ? "Suprimento removido." : "Suprimento não encontrado.");
    }


    private static void menuEquipamentos() {
        int opcao;
        do {
            System.out.println("\n--- EQUIPAMENTOS ---");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar");
            System.out.println("3 - Atualizar");
            System.out.println("4 - Remover");
            System.out.println("0 - Voltar");
            opcao = Console.lerInt("Opção: ");

            try {
                switch (opcao) {
                    case 1 -> cadastrarEquipamento();
                    case 2 -> listarEquipamentos();
                    case 3 -> atualizarEquipamento();
                    case 4 -> removerEquipamento();
                    case 0 -> { }
                    default -> System.out.println("Opção inválida.");
                }
            } catch (SQLException e) {
                System.out.println("Erro no banco de dados: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Atenção: " + e.getMessage());
            }
        } while (opcao != 0);
    }

    private static void cadastrarEquipamento() throws SQLException {
        String nome = Console.lerTexto("Nome: ");
        double peso = Console.lerDouble("Peso (kg): ");
        int quantidade = Console.lerInt("Quantidade em estoque: ");
        String descricao = Console.lerTexto("Descrição: ");
        String categoria = Console.lerTexto("Categoria (ex: Iluminação, Comunicação, Proteção): ");
        String estado = Console.lerTexto("Estado de conservação (ex: Novo, Bom, Regular): ");

        Equipamento e = new Equipamento(nome, peso, quantidade, descricao, categoria, estado);
        equipamentoService.cadastrar(e);
        System.out.println("Equipamento cadastrado com ID " + e.getId() + ".");
    }

    private static void listarEquipamentos() throws SQLException {
        List<Equipamento> lista = equipamentoService.listar();
        if (lista.isEmpty()) {
            System.out.println("Nenhum equipamento cadastrado.");
        }
        for (Equipamento e : lista) {
            System.out.println(e);
        }
    }

    private static void atualizarEquipamento() throws SQLException {
        int id = Console.lerInt("ID do equipamento: ");
        Equipamento e = equipamentoService.buscarPorId(id);
        if (e == null) {
            System.out.println("Equipamento não encontrado.");
            return;
        }
        System.out.println("(Aperte Enter para manter o valor atual)");
        e.setNome(Console.lerTexto("Nome", e.getNome()));
        e.setPeso(Console.lerDouble("Peso", e.getPeso()));
        e.setQuantidade(Console.lerInt("Quantidade em estoque", e.getQuantidade()));
        e.setDescricao(Console.lerTexto("Descrição", e.getDescricao()));
        e.setCategoria(Console.lerTexto("Categoria", e.getCategoria()));
        e.setEstadoConservacao(Console.lerTexto("Estado de conservação", e.getEstadoConservacao()));

        equipamentoService.atualizar(e);
        System.out.println("Equipamento atualizado.");
    }

    private static void removerEquipamento() throws SQLException {
        int id = Console.lerInt("ID do equipamento: ");
        System.out.println(equipamentoService.remover(id)
                ? "Equipamento removido." : "Equipamento não encontrado.");
    }


    private static void menuInventario() {
        int opcao;
        do {
            System.out.println("\n--- INVENTÁRIO ---");
            System.out.println("1 - Adicionar item ao inventário de um sobrevivente");
            System.out.println("2 - Consultar inventário de um sobrevivente");
            System.out.println("3 - Remover item do inventário");
            System.out.println("4 - Consultar quantidade disponível (estoque geral)");
            System.out.println("0 - Voltar");
            opcao = Console.lerInt("Opção: ");

            try {
                switch (opcao) {
                    case 1 -> adicionarAoInventario();
                    case 2 -> consultarInventario();
                    case 3 -> removerDoInventario();
                    case 4 -> consultarEstoque();
                    case 0 -> { }
                    default -> System.out.println("Opção inválida.");
                }
            } catch (SQLException e) {
                System.out.println("Erro no banco de dados: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Atenção: " + e.getMessage());
            }
        } while (opcao != 0);
    }

    private static void adicionarAoInventario() throws SQLException {
        int sobreviventeId = Console.lerInt("ID do sobrevivente: ");
        int itemId = Console.lerInt("ID do item (veja nas listagens de armas, suprimentos e equipamentos): ");
        int quantidade = Console.lerInt("Quantidade: ");

        inventarioService.adicionarItem(sobreviventeId, itemId, quantidade);
        System.out.println("Item adicionado ao inventário.");
    }

    private static void consultarInventario() throws SQLException {
        int sobreviventeId = Console.lerInt("ID do sobrevivente: ");
        Inventario inv = inventarioService.consultar(sobreviventeId);

        if (inv == null) {
            System.out.println("Esse sobrevivente não possui inventário.");
            return;
        }
        System.out.println("Inventário de " + inv.getSobrevivente().getNome() + ":");
        if (inv.getItens().isEmpty()) {
            System.out.println("  (vazio)");
        }
        for (ItemInventario ii : inv.getItens()) {
            System.out.println("  " + ii);
        }
        System.out.printf("Peso total carregado: %.2f kg%n", inv.getPesoTotal());
    }

    private static void removerDoInventario() throws SQLException {
        int sobreviventeId = Console.lerInt("ID do sobrevivente: ");
        int itemId = Console.lerInt("ID do item: ");
        int quantidade = Console.lerInt("Quantidade a remover: ");

        inventarioService.removerItem(sobreviventeId, itemId, quantidade);
        System.out.println("Item removido do inventário e devolvido ao estoque.");
    }

    private static void consultarEstoque() throws SQLException {
        System.out.println("--- Armas ---");
        armaService.listar().forEach(a ->
                System.out.println("[" + a.getId() + "] " + a.getNome() + ": " + a.getQuantidade() + " disponível(is)"));

        System.out.println("--- Suprimentos ---");
        suprimentoService.listar().forEach(s ->
                System.out.println("[" + s.getId() + "] " + s.getNome() + ": " + s.getQuantidade() + " disponível(is)"));

        System.out.println("--- Equipamentos ---");
        equipamentoService.listar().forEach(e ->
                System.out.println("[" + e.getId() + "] " + e.getNome() + ": " + e.getQuantidade() + " disponível(is)"));
    }
}
