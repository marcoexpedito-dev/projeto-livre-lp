package school.sptech.model;

public class Suprimento extends Item {

    private String categoria;
    private String validade;

    public Suprimento() {
    }

    public Suprimento(String nome, double peso, int quantidade, String descricao,
                      String categoria, String validade) {
        super(nome, peso, quantidade, descricao);
        this.categoria = categoria;
        this.validade = validade;
    }

    public Suprimento(int id, String nome, double peso, int quantidade, String descricao,
                      String categoria, String validade) {
        super(id, nome, peso, quantidade, descricao);
        this.categoria = categoria;
        this.validade = validade;
    }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public String getValidade() { return validade; }
    public void setValidade(String validade) { this.validade = validade; }

    @Override
    public String toString() {
        return super.toString() + " | categoria: " + categoria + " | validade: " + validade;
    }
}
