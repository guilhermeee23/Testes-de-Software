/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import trabalhotestes.CarrinhoDeCompras;
import trabalhotestes.Produto;

/**
 *
 * @author Guilherme Antunes
 */
public class CarrinhoTest {
    
      @Test
    public void testeAdicionarECalcularTotal() {
        Produto p1 = new Produto(1, "Caneta", 2.50, 100);
        Produto p2 = new Produto(2, "Caderno", 15.00, 50);

        CarrinhoDeCompras carrinho = new CarrinhoDeCompras();
        carrinho.adicionarProduto(p1, 3); 
        carrinho.adicionarProduto(p2, 2);

        double total = carrinho.calcularTotal();
        assertEquals(37.5, total, 0.0001);
    }

    @Test
    public void testeAdicionarMesmaProdutoAcumulaQuantidade() {
        Produto p = new Produto(1, "Lápis", 1.0, 10);
        CarrinhoDeCompras c = new CarrinhoDeCompras();
        c.adicionarProduto(p, 2);
        c.adicionarProduto(p, 3);
        assertEquals(5 * 1.0, c.calcularTotal(), 0.0001);
    }

    @Test
    public void testeRemoverProduto() {
        Produto p1 = new Produto(1, "Caneta", 2.50, 100);
        Produto p2 = new Produto(2, "Caderno", 15.00, 50);

        CarrinhoDeCompras carrinho = new CarrinhoDeCompras();
        carrinho.adicionarProduto(p1, 1);
        carrinho.adicionarProduto(p2, 1);

        carrinho.removerProduto(1);
        double total = carrinho.calcularTotal();
        assertEquals(15.0, total, 0.0001);
    }
}