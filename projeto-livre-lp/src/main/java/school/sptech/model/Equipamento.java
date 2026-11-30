package school.sptech.model;

public class Equipamento extends Item {

    private String categoria;
    private String estadoConservacao;

    public Equipamento() {
    }

    public Equipamento(String nome, double peso, int quantidade, String descricao,
                       String categoria, String estadoConservacao) {
        super(nome, peso, quantidade, descricao);
        this.categoria = categoria;
        this.estadoConservacao = estadoConservacao;
    }

    public Equipamento(int id, String nome, double peso, int quantidade, String descricao,
                       String categoria, String estadoConservacao) {
        super(id, nome, peso, quantidade, descricao);
        this.categoria = categoria;
        this.estadoConservacao = estadoConservacao;
    }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public String getEstadoConservacao() { return estadoConservacao; }
    public void setEstadoConservacao(String estadoConservacao) { this.estadoConservacao = estadoConservacao; }

    @Override
    public String toString() {
        return super.toString() + " | categoria: " + categoria
                + " | conservação: " + estadoConservacao;
    }
}
