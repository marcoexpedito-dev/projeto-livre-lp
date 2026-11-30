package school.sptech.service;

import school.sptech.model.Item;


class ItemValidador {

    private ItemValidador() {
    }

    static void validar(Item item) {
        if (item.getNome() == null || item.getNome().isBlank()) {
            throw new IllegalArgumentException("O nome é obrigatório.");
        }
        if (item.getPeso() <= 0) {
            throw new IllegalArgumentException("O peso deve ser maior que zero.");
        }
        if (item.getQuantidade() < 0) {
            throw new IllegalArgumentException("A quantidade não pode ser negativa.");
        }
    }
}
