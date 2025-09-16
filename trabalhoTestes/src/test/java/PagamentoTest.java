/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;
import trabalhotestes.CarrinhoDeCompras;
import trabalhotestes.DescontoService;
import trabalhotestes.NotaFiscalService;
import trabalhotestes.PagamentoService;
import trabalhotestes.Produto;
import trabalhotestes.VendaService;

/**
 *
 * @author Guilherme Antunes
 */
public class PagamentoTest {
    
   
    @Test
    public void vendaConcluidaQuandoPagamentoAprovado() {
        Produto p1 = new Produto(1, "Mouse", 50.0, 10);
        Produto p2 = new Produto(2, "Teclado", 150.0, 5);

        CarrinhoDeCompras carrinho = new CarrinhoDeCompras();
        carrinho.adicionarProduto(p1, 1); 
        carrinho.adicionarProduto(p2, 1); 

        DescontoService desconto = Mockito.mock(DescontoService.class);
        Mockito.when(desconto.aplicarDesconto(200.0)).thenReturn(200.0); 

        PagamentoService pagamento = Mockito.mock(PagamentoService.class);
        Mockito.when(pagamento.processarPagamento(200.0)).thenReturn(true);

        NotaFiscalService nota = Mockito.mock(NotaFiscalService.class);

        VendaService vendaService = new VendaService(desconto, pagamento, nota);
        boolean resultado = vendaService.realizarVenda(carrinho);

        assertTrue(resultado);
        
        assertEquals(9, p1.getEstoque());
        assertEquals(4, p2.getEstoque());

        ArgumentCaptor<Double> valorCaptor = ArgumentCaptor.forClass(Double.class);
        ArgumentCaptor<List> listaCaptor = ArgumentCaptor.forClass(List.class);

        Mockito.verify(nota, Mockito.times(1)).emitirNota(valorCaptor.capture(), listaCaptor.capture());

        assertEquals(200.0, valorCaptor.getValue(), 0.0001);
        
        assertEquals(2, listaCaptor.getValue().size());
    }

    @Test
    public void vendaFalhaQuandoPagamentoRecusadoENenhumaNotaEmitida() {
        Produto p = new Produto(1, "Monitor", 800.0, 2);
        CarrinhoDeCompras carrinho = new CarrinhoDeCompras();
        carrinho.adicionarProduto(p, 1);

        DescontoService desconto = Mockito.mock(DescontoService.class);
        Mockito.when(desconto.aplicarDesconto(Mockito.anyDouble())).thenAnswer(inv -> inv.getArgument(0));

        PagamentoService pagamento = Mockito.mock(PagamentoService.class);
        Mockito.when(pagamento.processarPagamento(800.0)).thenReturn(false);

        NotaFiscalService nota = Mockito.mock(NotaFiscalService.class);

        VendaService vendaService = new VendaService(desconto, pagamento, nota);

        boolean resultado = vendaService.realizarVenda(carrinho);

        assertFalse(resultado);
        
        assertEquals(2, p.getEstoque());
        Mockito.verify(nota, Mockito.never()).emitirNota(Mockito.anyDouble(), Mockito.anyList());
    }
}
