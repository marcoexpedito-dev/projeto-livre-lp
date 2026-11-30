package school.sptech.model;

import java.util.ArrayList;
import java.util.List;

public class Inventario {

    private int id;
    private Sobrevivente sobrevivente;
    private List<ItemInventario> itens = new ArrayList<>();

    public Inventario() {
    }

    public Inventario(int id, Sobrevivente sobrevivente) {
        this.id = id;
        this.sobrevivente = sobrevivente;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Sobrevivente getSobrevivente() { return sobrevivente; }
    public void setSobrevivente(Sobrevivente sobrevivente) { this.sobrevivente = sobrevivente; }

    public List<ItemInventario> getItens() { return itens; }
    public void setItens(List<ItemInventario> itens) { this.itens = itens; }

    public void adicionarItem(ItemInventario itemInventario) {
        itens.add(itemInventario);
    }

    public double getPesoTotal() {
        double total = 0;
        for (ItemInventario ii : itens) {
            total += ii.getPesoTotal();
        }
        return total;
    }
}
