package exercicio06;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
import java.util.Optional;

public final class Carrinho {
    private final List<ItemCarrinho> itens;
    private final BigDecimal desconto;

    public Carrinho() {
        this.itens = Collections.emptyList();
        this.desconto = BigDecimal.ZERO;
    }

    private Carrinho(List<ItemCarrinho> itens, BigDecimal desconto) {
        this.itens = Collections.unmodifiableList(new ArrayList<>(itens));
        this.desconto = desconto;
    }

    public List<ItemCarrinho> getItens() {
        return itens;
    }

    public BigDecimal getDesconto() {
        return desconto;
    }

    public Dinheiro calcularTotal() {
        if (itens.isEmpty()) {
            return new Dinheiro(BigDecimal.ZERO, Moeda.BRL);
        }

        BigDecimal subtotal = itens.stream()
                .map(item -> item.getProduto().getPreco().getValor().multiply(new BigDecimal(item.getQuantidade())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalComDesconto = subtotal.subtract(subtotal.multiply(desconto));

        return new Dinheiro(totalComDesconto, itens.get(0).getProduto().getPreco().getMoeda());
    }

    public Carrinho adicionarItem(Produto produto, int quantidade) {
        Optional<ItemCarrinho> itemExistente = itens.stream()
                .filter(item -> item.getProduto().equals(produto))
                .findFirst();

        List<ItemCarrinho> novaListaItens = new ArrayList<>(this.itens);
        if (itemExistente.isPresent()) {
            novaListaItens.remove(itemExistente.get());
            int novaQuantidade = itemExistente.get().getQuantidade() + quantidade;
            novaListaItens.add(new ItemCarrinho(produto, novaQuantidade));
        } else {
            novaListaItens.add(new ItemCarrinho(produto, quantidade));
        }

        return new Carrinho(novaListaItens, this.desconto);
    }

    public Carrinho removerItem(Produto produto) {
        List<ItemCarrinho> novaListaItens = new ArrayList<>(this.itens);
        novaListaItens.removeIf(item -> item.getProduto().equals(produto));
        return new Carrinho(novaListaItens, this.desconto);
    }

    public Carrinho aplicarCupom(BigDecimal percentual) {
        if (percentual == null || percentual.compareTo(BigDecimal.ZERO) < 0 || percentual.compareTo(new BigDecimal("0.30")) > 0) {
            throw new IllegalArgumentException("O cupom deve ser entre 0% e 30%.");
        }
        BigDecimal novoDesconto = percentual.setScale(2, RoundingMode.HALF_EVEN);
        return new Carrinho(this.itens, novoDesconto);
    }
}