package school.sptech.model;

public class Item {

    private int id;
    private String nome;
    private double peso;
    private int quantidade;
    private String descricao;

    public Item() {
    }

    public Item(String nome, double peso, int quantidade, String descricao) {
        this.nome = nome;
        this.peso = peso;
        this.quantidade = quantidade;
        this.descricao = descricao;
    }

    public Item(int id, String nome, double peso, int quantidade, String descricao) {
        this(nome, peso, quantidade, descricao);
        this.id = id;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public double getPeso() { return peso; }
    public void setPeso(double peso) { this.peso = peso; }

    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    @Override
    public String toString() {
        return "[" + id + "] " + nome + " | peso: " + peso + "kg | estoque: " + quantidade
                + " | " + descricao;
    }
}
