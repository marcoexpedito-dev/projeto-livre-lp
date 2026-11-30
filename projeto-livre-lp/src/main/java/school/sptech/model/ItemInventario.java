package school.sptech.model;

public class ItemInventario {

    private Item item;
    private int quantidade;

    public ItemInventario() {
    }

    public ItemInventario(Item item, int quantidade) {
        this.item = item;
        this.quantidade = quantidade;
    }

    public Item getItem() { return item; }
    public void setItem(Item item) { this.item = item; }

    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }

    public double getPesoTotal() {
        return item.getPeso() * quantidade;
    }

    @Override
    public String toString() {
        return "[" + item.getId() + "] " + item.getNome() + " x" + quantidade
                + " (" + String.format("%.2f", getPesoTotal()) + "kg)";
    }
}
