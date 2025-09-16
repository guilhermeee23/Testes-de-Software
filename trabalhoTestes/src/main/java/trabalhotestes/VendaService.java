/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabalhotestes;

import java.util.List;
import java.util.ArrayList;

/**
 *
 * @author Guilherme Antunes
 */
public class VendaService {

    private final DescontoService descontoService;
    private final PagamentoService pagamentoService;
    private final NotaFiscalService notaFiscalService;

    public VendaService(DescontoService descontoService,
                        PagamentoService pagamentoService,
                        NotaFiscalService notaFiscalService) {
        this.descontoService = descontoService;
        this.pagamentoService = pagamentoService;
        this.notaFiscalService = notaFiscalService;
    }

    public boolean realizarVenda(CarrinhoDeCompras carrinho) {
        if (carrinho == null) {
            throw new IllegalArgumentException("Carrinho não pode ser nulo");
        }

        double total = carrinho.calcularTotal();

        double totalComDesconto = descontoService != null
                ? descontoService.aplicarDesconto(total)
                : total;

        for (CarrinhoDeCompras.Item item : carrinho.getItens()) {
            Produto produto = item.getProduto();
            int quantidade = item.getQuantidade();
            if (produto.getEstoque() < quantidade) {
                return false;
            }
        }

        boolean pagamentoAprovado;
        try {
            pagamentoAprovado = pagamentoService.processarPagamento(totalComDesconto);
        } catch (RuntimeException e) {
 
            return false;
        }

        if (!pagamentoAprovado) {
            return false;
        }

        List<Produto> produtosNota = new ArrayList<>();
        for (CarrinhoDeCompras.Item item : carrinho.getItens()) {
            Produto produto = item.getProduto();
            int quantidade = item.getQuantidade();

            if (!produto.reduzirEstoque(quantidade)) {
                return false;
            }

            produtosNota.add(produto);
        }

        notaFiscalService.emitirNota(totalComDesconto, produtosNota);
        
        return true;
    }
}
