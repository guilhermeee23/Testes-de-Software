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
public class ExcecaoPagamentoTest {
    
     @Test
    public void quandoPagamentoLancarExcecaoVendaFalha() {
        Produto p = new Produto(1, "Impressora", 500.0, 3);
        CarrinhoDeCompras carrinho = new CarrinhoDeCompras();
        carrinho.adicionarProduto(p, 1);

        DescontoService desconto = Mockito.mock(DescontoService.class);
        Mockito.when(desconto.aplicarDesconto(Mockito.anyDouble())).thenAnswer(inv -> inv.getArgument(0));

        PagamentoService pagamento = Mockito.mock(PagamentoService.class);
        Mockito.when(pagamento.processarPagamento(Mockito.anyDouble())).thenThrow(new RuntimeException("Erro de gateway"));

        NotaFiscalService nota = Mockito.mock(NotaFiscalService.class);

        VendaService vendaService = new VendaService(desconto, pagamento, nota);

        boolean resultado = vendaService.realizarVenda(carrinho);

        assertFalse(resultado);
    
        assertEquals(3, p.getEstoque());
    
        Mockito.verify(nota, Mockito.never()).emitirNota(Mockito.anyDouble(), Mockito.anyList());
    }
}
