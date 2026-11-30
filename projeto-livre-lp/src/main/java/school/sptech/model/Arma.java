package school.sptech.model;

public class Arma extends Item {

    private String tipo;
    private int dano;
    private int durabilidade;

    public Arma() {
    }

    public Arma(String nome, double peso, int quantidade, String descricao,
                String tipo, int dano, int durabilidade) {
        super(nome, peso, quantidade, descricao);
        this.tipo = tipo;
        this.dano = dano;
        this.durabilidade = durabilidade;
    }

    public Arma(int id, String nome, double peso, int quantidade, String descricao,
                String tipo, int dano, int durabilidade) {
        super(id, nome, peso, quantidade, descricao);
        this.tipo = tipo;
        this.dano = dano;
        this.durabilidade = durabilidade;
    }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public int getDano() { return dano; }
    public void setDano(int dano) { this.dano = dano; }

    public int getDurabilidade() { return durabilidade; }
    public void setDurabilidade(int durabilidade) { this.durabilidade = durabilidade; }

    @Override
    public String toString() {
        return super.toString() + " | tipo: " + tipo + " | dano: " + dano
                + " | durabilidade: " + durabilidade;
    }
}
