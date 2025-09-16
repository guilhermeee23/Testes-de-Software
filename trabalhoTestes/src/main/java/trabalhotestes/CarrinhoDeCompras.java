/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabalhotestes;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author Guilherme Antunes
 */
public class CarrinhoDeCompras {
    public static class Item {
        private final Produto produto;
        private int quantidade;

        public Item(Produto produto, int quantidade) {
            this.produto = produto;
            this.quantidade = quantidade;
        }

        public Produto getProduto() { return produto; }
        public int getQuantidade() { return quantidade; }
        public void setQuantidade(int quantidade) { this.quantidade = quantidade; }
    }

    private final Map<Integer, Item> itens = new LinkedHashMap<>();

    public void adicionarProduto(Produto produto, int quantidade) {
        if (produto == null) throw new IllegalArgumentException("Produto não pode ser nulo");
        if (quantidade <= 0) throw new IllegalArgumentException("Quantidade deve ser > 0");

        Item existente = itens.get(produto.getId());
        if (existente != null) {
            existente.setQuantidade(existente.getQuantidade() + quantidade);
        } else {
            itens.put(produto.getId(), new Item(produto, quantidade));
        }
    }

    public void removerProduto(int produtoId) {
        itens.remove(produtoId);
    }

    public double calcularTotal() {
        double total = 0.0;
        for (Item item : itens.values()) {
            total += item.getProduto().getPreco() * item.getQuantidade();
        }
        return total;
    }

    public List<Item> getItens() {
        return new ArrayList<>(itens.values());
    }
}
